package editor.strategy;

public class BoldStrategy implements TextFormatStrategy {
    @Override
    public String apply(String input) { return "**" + input + "**"; }
    @Override
    public String name() { return "bold"; }
}
