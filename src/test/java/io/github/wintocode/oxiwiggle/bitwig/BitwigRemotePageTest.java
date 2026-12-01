package io.github.wintocode.oxiwiggle.bitwig;

import com.bitwig.extension.controller.api.ControllerHost;
import com.bitwig.extension.controller.api.CursorRemoteControlsPage;
import com.bitwig.extension.controller.api.CursorTrack;
import com.bitwig.extension.controller.api.PinnableCursorDevice;
import com.bitwig.extension.controller.api.Track;
import com.bitwig.extension.callback.IntegerValueChangedCallback;
import com.bitwig.extension.callback.StringValueChangedCallback;
import io.github.wintocode.oxiwiggle.Checks;
import java.lang.reflect.Proxy;
import java.util.*;
import java.util.function.Supplier;

/** Runs the adapter against scheduled cursor reads, with independent inspection and editing pages. */
public final class BitwigRemotePageTest {
    private final Map<Object, Supplier<?>> reads = new IdentityHashMap<>();
    private final Map<Object, Double> edits = new IdentityHashMap<>();
    private final Map<Object, Object> observers = new IdentityHashMap<>();
    private final Queue<Runnable> tasks = new ArrayDeque<>();
    private final List<com.bitwig.extension.controller.api.TrackBank> banks = new ArrayList<>();
    private int selections;
    private final ControllerHost host = proxy(ControllerHost.class);
    private final CursorTrack track = proxy(CursorTrack.class);
    private final PinnableCursorDevice device = track.createCursorDevice();
    private final Track root = host.getProject().getRootTrackGroup();
    private final boolean[] projectPages = {false, true};
    private final boolean[] trackPages = {false, true};
    private final BitwigRemotePage adapter;

    private <T> T proxy(Class<T> type) {
        Map<String, Object> children = new HashMap<>();
        return type.cast(Proxy.newProxyInstance(type.getClassLoader(), new Class<?>[]{type}, (self, method, args) -> {
            switch (method.getName()) {
                case "addValueObserver" -> { observers.put(self, args[0]); return null; }
                case "scheduleTask" -> { tasks.add((Runnable) args[0]); return null; }
                case "createTrackBank" -> {
                    var bank = proxy(com.bitwig.extension.controller.api.TrackBank.class);
                    banks.add(bank);
                    return bank;
                }
                case "selectChannel" -> { selections++; return null; }
                case "getItemAt" -> { return children.computeIfAbsent("item" + args[0], ignored -> proxy(Track.class)); }
                case "setShouldShowClipLauncherFeedback", "markInterested", "setContentFilter", "followCursorTrack" -> { return null; }
                case "get" -> { return reads.get(self).get(); }
                case "set" -> { reads.put(self, () -> args[0]); return null; }
                case "inc" -> { edits.merge(self, (double) args[0], Double::sum); return null; }
                default -> {
                    if (!method.getReturnType().isInterface()) throw new AssertionError(method);
                    String key = method.getName() + Arrays.toString(args);
                    return children.computeIfAbsent(key, ignored -> proxy(method.getReturnType()));
                }
            }
        }));
    }

    private BitwigRemotePageTest() {
        setupScope(root, "project", projectPages);
        setupScope(track, "track", trackPages);
        reads.put(track.exists(), () -> true);
        reads.put(device.exists(), () -> true);
        reads.put(device.name(), () -> "Synth");
        reads.put(device.position(), () -> 0);
        reads.put(device.hasPrevious(), () -> false);
        reads.put(device.hasNext(), () -> false);
        reads.put(device.createSiblingsDeviceBank(1).itemCount(), () -> 1);
        setupEditor(device.createCursorRemoteControlsPage(8), "Synth");
        adapter = new BitwigRemotePage(host, track);
        adapter.observe(() -> {}, () -> {}, (position, id) -> {});
        settle();
    }

    private void setupScope(Track owner, String label, boolean[] pages) {
        var inspector = owner.createCursorRemoteControlsPage("oxiwiggle-" + label + "-inspect", 8, "");
        reads.put(inspector.pageCount(), () -> pages.length);
        for (int i = 0; i < 8; i++) {
            int slot = i;
            reads.put(inspector.getParameter(i).exists(), () -> slot == 0 && pages[inspector.selectedPageIndex().get()]);
        }
        setupEditor(owner.createCursorRemoteControlsPage(8), label);
    }

    private void setupEditor(CursorRemoteControlsPage page, String name) {
        reads.put(page.pageCount(), () -> 2);
        reads.put(page.selectedPageIndex(), () -> 1);
        var slot = page.getParameter(0);
        reads.put(slot.exists(), () -> true);
        reads.put(slot.name(), () -> name);
        reads.put(slot.value(), () -> 0.25);
        reads.put(slot.value().discreteValueCount(), () -> 0);
        reads.put(slot.value().displayedValue(), () -> "25%");
    }

    private void settle() {
        for (int i = 0; !tasks.isEmpty(); i++) {
            Checks.that(i < 100, "scan settles");
            tasks.remove().run();
        }
    }

    private void step(int direction, String name, int position) {
        adapter.navigateDevice(direction);
        settle();
        Checks.that(adapter.deviceName().equals(name), "expected target " + name);
        Checks.equal(position, adapter.devicePosition().index());
    }

    public static void run() {
        var test = new BitwigRemotePageTest();
        test.verify();
        test.filteredTracks();
    }

    private void filteredTracks() {
        var candidates = banks.get(0);
        var visible = banks.get(1);
        var types = List.of("Audio", "Effect", "Group", "Master");
        reads.put(visible.itemCount(), types::size);
        reads.put(visible.scrollPosition(), () -> 0);
        reads.put(candidates.getItemAt(0).exists(), () -> true);
        reads.put(candidates.getItemAt(0).trackType(), () -> types.get(candidates.scrollPosition().get()));
        adapter.findFilteredTrack(1, () -> true, Runnable::run);
        settle();
        Checks.equal(1, selections);
        Checks.equal(2, candidates.scrollPosition().get());
        reads.put(visible.scrollPosition(), () -> 2);
        adapter.findFilteredTrack(1, () -> true, Runnable::run);
        settle();
        Checks.equal(1, selections);
        adapter.findFilteredTrack(-1, () -> true, Runnable::run);
        settle();
        Checks.equal(2, selections);
        Checks.equal(0, candidates.scrollPosition().get());
    }

    private void verify() {
        step(-1, "Track", 1);
        Checks.that(adapter.read(0).name().equals("track"), "track slot label");
        adapter.increment(0, 0.1);
        step(-1, "Project", 0);
        step(-1, "Project", 0);
        Checks.that(adapter.read(0).name().equals("project"), "project slot label");
        adapter.increment(0, 0.2);
        Checks.that(edits.get(track.createCursorRemoteControlsPage(8).getParameter(0).value()) == 0.1, "track edit");
        Checks.that(edits.get(root.createCursorRemoteControlsPage(8).getParameter(0).value()) == 0.2, "project edit");
        step(1, "Track", 1);
        step(1, "Synth", 2);
        step(1, "Synth", 2);
        trackPages[1] = false;
        adapter.navigateDevice(-1);
        adapter.increment(0, 0.3);
        Checks.equal(2, edits.size());
        settle();
        Checks.that(adapter.deviceName().equals("Project"), "newly emptied track skipped");
        step(1, "Synth", 1);
        projectPages[1] = false;
        step(-1, "Synth", 0);
        trackPages[1] = true;
        step(-1, "Track", 0);
        reads.put(device.exists(), () -> false);
        step(1, "Track", 0);
        Checks.equal(1, adapter.devicePosition().count());

        reads.put(device.exists(), () -> true);
        ((IntegerValueChangedCallback) observers.get(device.position())).valueChanged(0);
        Checks.that(adapter.deviceName().equals("Synth"), "mouse device selection restores device editing");

        adapter.navigateDevice(-1);
        tasks.remove().run();
        trackPages[1] = false;
        reads.put(track.channelId(), () -> "next-track");
        var bank = banks.get(1);
        reads.put(bank.itemCount(), () -> 2);
        reads.put(bank.scrollPosition(), () -> 1);
        ((StringValueChangedCallback) observers.get(track.channelId())).valueChanged("next-track");
        settle();
        Checks.that(adapter.deviceName().equals("Synth"), "track switch cancels pending navigation");
        Checks.equal(1, adapter.devicePosition().count());
    }
}
