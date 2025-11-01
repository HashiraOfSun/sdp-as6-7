package editor.strategy;

public class ItalicStrategy implements TextFormatStrategy {
    @Override
    public String apply(String input) { return "_" + input + "_"; }
    @Override
    public String name() { return "italic"; }
}
