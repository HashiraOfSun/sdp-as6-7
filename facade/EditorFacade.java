package editor.facade;

import editor.core.TextEditor;
import editor.strategy.*;
import editor.decorator.*;
import editor.observer.*;
import editor.storage.*;

public class EditorFacade {
    private final TextEditor editor;
    private Storage storage = new LocalFileStorage();

    public EditorFacade(TextEditor editor) {
        this.editor = editor;
    }

    public void useAdapterStorage() {
        this.storage = new LegacySaverAdapter();
    }

    public void useLocalStorage() {
        this.storage = new LocalFileStorage();
    }

    public void setFormat(String format) {
        switch (format.toLowerCase()) {
            case "bold" -> editor.setStrategy(new BoldStrategy());
            case "italic" -> editor.setStrategy(new ItalicStrategy());
            case "underline" -> editor.setStrategy(new UnderlineStrategy());
            default -> editor.setStrategy(new PlainStrategy());
        }
    }

    public void addProcessor(String name) {
        TextProcessor base = new BaseProcessor();
        if ("trim".equalsIgnoreCase(name)) {
            editor.setProcessor(new TrimDecorator(base));
        } else if ("upper".equalsIgnoreCase(name)) {
            editor.setProcessor(new UppercaseDecorator(base));
        } else {
            editor.setProcessor(base);
        }
    }

    public void attachDefaultObservers(String autosavePath) {
        editor.addObserver(new LogObserver());
        editor.addObserver(new SpellCheckObserver());
        editor.addObserver(new AutosaveObserver(storage, autosavePath));
    }

    public void detachObserver(String name) {
        editor.removeObserver(name);
    }

    public void type(String text) {
        editor.type(text);
    }

    public void save(String path) {
        editor.save(storage, path);
    }

    public String readAll() {
        return editor.getText();
    }
}
