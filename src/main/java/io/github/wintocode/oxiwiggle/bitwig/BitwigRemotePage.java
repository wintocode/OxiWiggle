package io.github.wintocode.oxiwiggle.bitwig;

import io.github.wintocode.oxiwiggle.surface.SurfaceColours;

import java.util.function.Consumer;

import java.util.function.BooleanSupplier;

import com.bitwig.extension.controller.api.ControllerHost;
import com.bitwig.extension.controller.api.CursorRemoteControlsPage;
import com.bitwig.extension.controller.api.CursorTrack;
import com.bitwig.extension.controller.api.DeviceBank;
import com.bitwig.extension.controller.api.PinnableCursorDevice;
import com.bitwig.extension.controller.api.TrackBank;
import com.bitwig.extension.controller.api.TrackBankContentFilter;
import io.github.wintocode.oxiwiggle.display.PageText;
import io.github.wintocode.oxiwiggle.surface.RemotePage;
import java.util.function.BiConsumer;

public final class BitwigRemotePage implements RemotePage {
    private final ControllerHost host;
    private final TrackBank candidateBank;
    private final CursorTrack track;
    private final PinnableCursorDevice device;
    private final CursorRemoteControlsPage page;
    private final DeviceBank siblings;
    private final TrackBank visibleTracks;
    private final RemoteScope project;
    private final RemoteScope trackScope;
    private RemoteScope active;
    private Runnable refresh;
    private boolean scanning;
    private int pendingDirection;
    private boolean movingDevice;

    public BitwigRemotePage(ControllerHost host, CursorTrack track) {
        this.track = track;
        this.host = host;
        candidateBank = host.createTrackBank(1, 0, 0, true);
        candidateBank.setContentFilter(TrackBankContentFilter.ALL_VISIBLE_CHANNELS);
        candidateBank.setShouldShowClipLauncherFeedback(false);
        candidateBank.scrollPosition().markInterested();
        candidateBank.getItemAt(0).exists().markInterested();
        candidateBank.getItemAt(0).trackType().markInterested();
        visibleTracks = host.createTrackBank(1, 0, 0, true);
        visibleTracks.setContentFilter(TrackBankContentFilter.ALL_VISIBLE_CHANNELS);
        visibleTracks.followCursorTrack(track);
        device = track.createCursorDevice();
        siblings = device.createSiblingsDeviceBank(1);
        page = device.createCursorRemoteControlsPage(SLOT_COUNT);
        project = new RemoteScope(host, host.getProject().getRootTrackGroup(), "oxiwiggle-project-inspect");
        trackScope = new RemoteScope(host, track, "oxiwiggle-track-inspect");
    }

    public void observe(Runnable changed, Runnable selectionChanged,
                        BiConsumer<PagePosition, String> trackPositionChanged) {
        refresh = selectionChanged;
        track.color().addValueObserver((r, g, b) -> changed.run());
        track.name().addValueObserver(ignored -> selectionChanged.run());
        track.position().addValueObserver(ignored -> selectionChanged.run());
        track.hasPrevious().markInterested();
        track.hasNext().markInterested();
        track.isGroup().markInterested();
        visibleTracks.scrollPosition().markInterested();
        visibleTracks.itemCount().markInterested();
        Runnable updateTrackPosition = () -> {
            trackPositionChanged.accept(trackPosition(), trackId());
            changed.run();
        };
        track.exists().addValueObserver(ignored -> {
            selectionChanged.run();
            updateTrackPosition.run();
        });
        track.channelId().addValueObserver(ignored -> {
            active = null;
            trackScope.populated = false;
            movingDevice = false;
            pendingDirection = 0;
            rescan();
            selectionChanged.run();
            updateTrackPosition.run();
        });
        visibleTracks.scrollPosition().addValueObserver(ignored -> updateTrackPosition.run());
        visibleTracks.itemCount().addValueObserver(ignored -> updateTrackPosition.run());
        device.exists().addValueObserver(ignored -> selectionChanged.run());
        device.name().addValueObserver(ignored -> selectionChanged.run());
        device.position().addValueObserver(ignored -> {
            active = null;
            pendingDirection = 0;
            movingDevice = false;
            selectionChanged.run();
        });
        siblings.itemCount().addValueObserver(ignored -> changed.run());
        device.hasPrevious().markInterested();
        device.hasNext().markInterested();
        observePage(page, changed, selectionChanged, false);
        observePage(project.editing, changed, selectionChanged, true);
        observePage(trackScope.editing, changed, selectionChanged, true);
        rescan();
    }

    private void observePage(CursorRemoteControlsPage binding, Runnable changed, Runnable selectionChanged, boolean scoped) {
        binding.pageCount().addValueObserver(ignored -> {
            if (scoped) rescan();
            changed.run();
        });
        binding.selectedPageIndex().addValueObserver(ignored -> selectionChanged.run());
        binding.getName().addValueObserver(ignored -> selectionChanged.run());
        for (int i = 0; i < SLOT_COUNT; i++) {
            var slot = binding.getParameter(i);
            slot.exists().addValueObserver(ignored -> {
                if (scoped) rescan();
                changed.run();
            });
            slot.name().addValueObserver(ignored -> changed.run());
            var value = slot.value();
            value.addValueObserver(ignored -> changed.run());
            value.displayedValue().addValueObserver(ignored -> changed.run());
            value.discreteValueCount().addValueObserver(ignored -> changed.run());
        }
    }

    private CursorRemoteControlsPage binding() {
        return active == null ? page : active.editing;
    }

    private void rescan() {
        scanning = true;
        int[] remaining = {2};
        Runnable finished = () -> {
            if (--remaining[0] != 0) return;
            scanning = false;
            if (active != null && !active.populated || active == null && !device.exists().get()) {
                active = device.exists().get() ? null : trackScope.populated ? trackScope : project.populated ? project : null;
            }
            int direction = pendingDirection;
            pendingDirection = 0;
            if (direction != 0) step(direction);
            refresh.run();
        };
        project.scan(finished);
        trackScope.scan(finished);
    }

    private boolean hasPage(int pageIndex) {
        return (active == project || track.exists().get() && (active != null || device.exists().get()))
                && pageIndex >= 0 && pageIndex < binding().pageCount().get();
    }

    @Override public String title() {
        int pageIndex = binding().selectedPageIndex().get();
        return hasPage(pageIndex) ? PageText.title(binding().getName().get(), pageIndex) : "No page";
    }

    @Override public PagePosition pagePosition() {
        if (!hasPage(binding().selectedPageIndex().get())) return new PagePosition(-1, 0);
        return new PagePosition(binding().selectedPageIndex().get(), binding().pageCount().get());
    }

    @Override public void navigatePage(int direction) {
        if (!hasPage(binding().selectedPageIndex().get())) return;
        if (direction > 0) binding().selectNextPage(false);
        else binding().selectPreviousPage(false);
    }

    @Override public int remoteScope() { return active == project ? 0 : active == trackScope ? 1 : 2; }
    @Override public int trackColour() {
        var colour = track.color();
        return SurfaceColours.rgb(colour.red(), colour.green(), colour.blue());
    }

    @Override public String deviceName() {
        if (active == project) return "Project";
        if (active == trackScope) return "Track";
        if (!device.exists().get()) return "No device";
        return PageText.field(device.name().get(), Integer.MAX_VALUE, "Device");
    }

    @Override public PagePosition devicePosition() {
        int projectCount = project.populated ? 1 : 0;
        int offset = projectCount + (trackScope.populated ? 1 : 0);
        int count = offset + (device.exists().get() ? siblings.itemCount().get() : 0);
        int index = active == project ? 0 : active == trackScope ? projectCount : offset + device.position().get();
        return new PagePosition(count == 0 ? -1 : index, count);
    }

    @Override public void navigateDevice(int direction) {
        if (active == null && device.exists().get() && (direction > 0 || device.hasPrevious().get())) {
            pendingDirection = 0;
            step(direction);
            return;
        }
        pendingDirection = direction;
        if (!scanning) rescan();
    }

    private void step(int direction) {
        if (active == null && device.exists().get()) {
            if (direction > 0 && device.hasNext().get()) {
                movingDevice = true;
                device.selectNext();
            } else if (direction < 0 && device.hasPrevious().get()) {
                movingDevice = true;
                device.selectPrevious();
            } else if (direction < 0) {
                active = trackScope.populated ? trackScope : project.populated ? project : null;
            }
        } else if (active == trackScope && direction < 0 && project.populated) {
            active = project;
        } else if (active == project && direction > 0 && trackScope.populated) {
            active = trackScope;
        } else if (direction > 0 && device.exists().get()) {
            active = null;
            if (device.position().get() > 0) {
                movingDevice = true;
                device.selectFirst();
            }
        }
        refresh.run();
    }

    @Override public String trackName() {
        if (!track.exists().get()) return "No track";
        return PageText.field(track.name().get(), Integer.MAX_VALUE, "Track");
    }

    @Override public String trackId() {
        return track.exists().get() ? track.channelId().get() : "";
    }

    @Override public PagePosition trackPosition() {
        if (!track.exists().get()) return new PagePosition(-1, 0);
        return new PagePosition(visibleTracks.scrollPosition().get(), visibleTracks.itemCount().get());
    }

    @Override public void findFilteredTrack(int direction, BooleanSupplier current,
                                            Consumer<Runnable> found) {
        PagePosition origin = trackPosition();
        if (origin.index() >= 0) seek(origin.index() + direction, direction, current, found);
    }

    private void seek(int index, int direction, BooleanSupplier current,
                      Consumer<Runnable> found) {
        if (!current.getAsBoolean() || index < 0 || index >= visibleTracks.itemCount().get()) return;
        candidateBank.scrollPosition().set(index);
        host.scheduleTask(() -> checkCandidate(index, direction, current, found, 10), 20);
    }

    private void checkCandidate(int index, int direction, BooleanSupplier current,
                                Consumer<Runnable> found, int retries) {
        if (!current.getAsBoolean()) return;
        var item = candidateBank.getItemAt(0);
        String type = item.trackType().get();
        if (candidateBank.scrollPosition().get() != index || !item.exists().get() || type.isEmpty()) {
            if (retries > 0) host.scheduleTask(() -> checkCandidate(index, direction, current, found, retries - 1), 20);
            return;
        }
        if ("Effect".equals(type) || "Master".equals(type)) seek(index + direction, direction, current, found);
        else found.accept(() -> track.selectChannel(item));
    }

    @Override public boolean navigateTrack(int direction) {
        if (!track.exists().get()) return false;
        if (direction > 0 && track.hasNext().get()) {
            track.selectNext();
            return true;
        }
        if (direction < 0 && track.hasPrevious().get()) {
            track.selectPrevious();
            return true;
        }
        return false;
    }

    @Override public void toggleTrackGroup() {
        if (track.exists().get() && track.isGroup().get()) track.isGroupExpanded().toggle();
    }

    @Override public Reading read(int index) {
        if (!hasPage(binding().selectedPageIndex().get()) || !binding().getParameter(index).exists().get()) {
            return new Reading("", false, 0, 0);
        }
        var value = binding().getParameter(index).value();
        return new Reading(binding().getParameter(index).name().get(), true, value.get(),
                value.discreteValueCount().get(), value.displayedValue().get());
    }

    @Override public void increment(int index, double normalizedDelta) {
        if (!movingDevice && pendingDirection == 0 && read(index).usable()) binding().getParameter(index).value().inc(normalizedDelta);
    }
}
