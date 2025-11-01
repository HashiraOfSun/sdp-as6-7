package editor.decorator;

public class UppercaseDecorator implements TextProcessor {
    private final TextProcessor inner;
    public UppercaseDecorator(TextProcessor inner) { this.inner = inner; }
    @Override
    public String process(String input) { return inner.process(input).toUpperCase(); }
}
