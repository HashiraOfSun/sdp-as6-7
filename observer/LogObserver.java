package editor.observer;

public class LogObserver implements EditorObserver {
    @Override
    public void onEvent(EditorEvent event, String payload) {
        System.out.println("[LOG] " + event + " :: " + payload);
    }
    @Override
    public String name() { return "logger"; }
}
