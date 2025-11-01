package editor.observer;

public interface EditorObserver {
    void onEvent(EditorEvent event, String payload);
    String name();
}
