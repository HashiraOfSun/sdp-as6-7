package editor.strategy;

public class UnderlineStrategy implements TextFormatStrategy {
    @Override
    public String apply(String input) { return "__" + input + "__"; }
    @Override
    public String name() { return "underline"; }
}
