package io.github.wintocode.oxiwiggle.surface;

public final class SurfaceColours {
    public static final String[] NAMES = {"Project Remotes", "Track Remotes", "Device Remotes",
            "Mixer", "Transport", "Scenes"};
    public static final int[] DEFAULTS = {0x5500fe, 0x0000fe, 0xff2000, 0xaaaaa9, 0xff00a9, 0xbfaa00};
    private final int[] colours = DEFAULTS.clone();
    private static final double BRIGHTNESS = 24.0 / 255;

    public int get(int index) { return scale(colours[index]); }
    public void set(int index, int colour) { colours[index] = colour; }
    public int scale(int colour) {
        int red = (int) Math.round((colour >> 16 & 255) * BRIGHTNESS);
        int green = (int) Math.round((colour >> 8 & 255) * BRIGHTNESS);
        int blue = (int) Math.round((colour & 255) * BRIGHTNESS);
        return red << 16 | green << 8 | blue;
    }
    public static int rgb(float red, float green, float blue) {
        return Math.round(Math.clamp(red, 0, 1) * 255) << 16
                | Math.round(Math.clamp(green, 0, 1) * 255) << 8
                | Math.round(Math.clamp(blue, 0, 1) * 255);
    }
}
