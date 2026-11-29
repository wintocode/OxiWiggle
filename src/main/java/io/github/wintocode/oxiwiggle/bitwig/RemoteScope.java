package io.github.wintocode.oxiwiggle.bitwig;

import com.bitwig.extension.controller.api.ControllerHost;
import com.bitwig.extension.controller.api.CursorRemoteControlsPage;
import com.bitwig.extension.controller.api.Track;
import static io.github.wintocode.oxiwiggle.surface.RemotePage.SLOT_COUNT;

/** Reads hidden pages through a separate, named Bitwig cursor. */
final class RemoteScope {
    final CursorRemoteControlsPage editing;
    private final CursorRemoteControlsPage inspector;
    private final ControllerHost host;
    private int generation;
    boolean populated;

    RemoteScope(ControllerHost host, Track owner, String id) {
        this.host = host;
        editing = owner.createCursorRemoteControlsPage(SLOT_COUNT);
        inspector = owner.createCursorRemoteControlsPage(id, SLOT_COUNT, "");
        inspector.pageCount().markInterested();
        inspector.selectedPageIndex().markInterested();
        for (int i = 0; i < SLOT_COUNT; i++) inspector.getParameter(i).exists().markInterested();
    }

    void scan(Runnable finished) {
        int token = ++generation;
        host.scheduleTask(() -> inspect(token, 0, finished), 100);
    }

    private void inspect(int token, int index, Runnable finished) {
        if (token != generation) return;
        if (index >= inspector.pageCount().get()) {
            populated = false;
            finished.run();
            return;
        }
        inspector.selectedPageIndex().set(index);
        host.scheduleTask(() -> {
            if (token != generation) return;
            if (inspector.selectedPageIndex().get() != index) {
                scan(finished);
                return;
            }
            for (int i = 0; i < SLOT_COUNT; i++) {
                if (inspector.getParameter(i).exists().get()) {
                    populated = true;
                    finished.run();
                    return;
                }
            }
            inspect(token, index + 1, finished);
        }, 100);
    }
}
