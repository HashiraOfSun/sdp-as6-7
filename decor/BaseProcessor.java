package editor.decorator;

public class BaseProcessor implements TextProcessor {
    @Override
    public String process(String input) { return input; }
}
