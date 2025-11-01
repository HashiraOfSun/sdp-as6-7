package editor.observer;

import editor.storage.Storage;

public class AutosaveObserver implements EditorObserver {
    private final Storage storage;
    private final String path;

    public AutosaveObserver(Storage storage, String path) {
        this.storage = storage;
        this.path = path;
    }

    @Override
    public void onEvent(EditorEvent event, String payload) {
        if (event == EditorEvent.TEXT_TYPED) {
            storage.save(path, payload);
            System.out.println("[AUTOSAVE] Сохранено черновик: " + path);
        }
    }
    @Override
    public String name() { return "autosave"; }
}
