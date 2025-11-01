package editor.observer;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class SpellCheckObserver implements EditorObserver {
    private final Set<String> banned = new HashSet<>(Arrays.asList("hte", "recieve", "teh"));
    @Override
    public void onEvent(EditorEvent event, String payload) {
        if (event == EditorEvent.TEXT_TYPED) {
            for (String w : payload.split("\s+")) {
                if (banned.contains(w.toLowerCase())) {
                    System.out.println("[SPELLCHECK] Возможно опечатка: '" + w + "'");
                }
            }
        }
    }
    @Override
    public String name() { return "spellchecker"; }
}
