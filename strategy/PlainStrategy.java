package editor.strategy;

public class PlainStrategy implements TextFormatStrategy {
    @Override
    public String apply(String input) { return input; }
    @Override
    public String name() { return "plain"; }
}
