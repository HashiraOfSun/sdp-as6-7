package editor.core;

import editor.strategy.TextFormatStrategy;
import editor.strategy.PlainStrategy;
import editor.decorator.TextProcessor;
import editor.decorator.BaseProcessor;
import editor.observer.EditorObserver;
import editor.observer.EditorEvent;
import editor.storage.Storage;

import java.util.ArrayList;
import java.util.List;

public class TextEditor {
    private final StringBuilder buffer = new StringBuilder();
    private TextFormatStrategy strategy = new PlainStrategy();
    private TextProcessor processor = new BaseProcessor();
    private final List<EditorObserver> observers = new ArrayList<>();

    public void setStrategy(TextFormatStrategy s) {
        this.strategy = s;
        notifyObservers(EditorEvent.FORMAT_CHANGED, s.name());
    }

    public void setProcessor(TextProcessor p) {
        this.processor = p;
    }

    public void type(String text) {
        String formatted = strategy.apply(text);
        String processed = processor.process(formatted);
        if (buffer.length() > 0) buffer.append(System.lineSeparator());
        buffer.append(processed);
        notifyObservers(EditorEvent.TEXT_TYPED, processed);
    }

    public String getText() {
        return buffer.toString();
    }

    public void save(Storage storage, String path) {
        storage.save(path, buffer.toString());
        notifyObservers(EditorEvent.SAVED, path);
    }

    public void addObserver(EditorObserver o) { observers.add(o); }
    public void removeObserver(String name) {
        observers.removeIf(o -> o.name().equalsIgnoreCase(name));
    }
    public void clearObservers() { observers.clear(); }

    private void notifyObservers(EditorEvent event, String payload) {
        for (EditorObserver o : observers) o.onEvent(event, payload);
    }
}
