package editor.decorator;

public class TrimDecorator implements TextProcessor {
    private final TextProcessor inner;
    public TrimDecorator(TextProcessor inner) { this.inner = inner; }
    @Override
    public String process(String input) { return inner.process(input).trim(); }
}
