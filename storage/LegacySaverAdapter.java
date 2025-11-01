package editor.storage;

import java.nio.charset.StandardCharsets;

public class LegacySaverAdapter implements Storage {
    private final LegacySaver legacy = new LegacySaver();
    @Override
    public void save(String path, String content) {
        try {
            legacy.writeBytes(path, content.getBytes(StandardCharsets.UTF_8));
        } catch (Exception e) {
            throw new RuntimeException("Adapter: ошибка сохранения", e);
        }
    }
}
