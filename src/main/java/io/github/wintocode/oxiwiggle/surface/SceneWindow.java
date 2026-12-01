package io.github.wintocode.oxiwiggle.surface;

public interface SceneWindow {
    int SIZE = 8;
    void indicate(boolean active);
    int count();
    void scrollTo(int first);
    /** Returns null while the scene is absent from the observed window. */
    String name(int sceneIndex);
    /** Returns an optional status message for the display. */
    String record(int sceneIndex);
    void launch(int sceneIndex);
}
