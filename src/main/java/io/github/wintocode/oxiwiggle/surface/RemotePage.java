package io.github.wintocode.oxiwiggle.surface;

import java.util.function.Consumer;

import java.util.function.BooleanSupplier;

public interface RemotePage {
    int SLOT_COUNT = 8;

    record Reading(String name, boolean available, double normalized, int discreteCount, String displayedValue) {
        public Reading(String name, boolean available, double normalized, int discreteCount) {
            this(name, available, normalized, discreteCount, "");
        }

        public boolean usable() { return available && Double.isFinite(normalized); }
    }

    /** Printable OLED title, limited to 20 characters. */
    String title();
    record PagePosition(int index, int count) {}

    PagePosition pagePosition();
    void navigatePage(int direction);
    String deviceName();
    PagePosition devicePosition();
    void navigateDevice(int direction);
    default int remoteScope() { return 2; }
    default int trackColour() { return 0xffffff; }
    String trackName();
    String trackId();
    PagePosition trackPosition();
    void findFilteredTrack(int direction, BooleanSupplier current, Consumer<Runnable> found);
    boolean navigateTrack(int direction);
    void toggleTrackGroup();
    Reading read(int index);
    void increment(int index, double normalizedDelta);
}
