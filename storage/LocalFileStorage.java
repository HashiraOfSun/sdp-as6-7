package editor.storage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class LocalFileStorage implements Storage {
    @Override
    public void save(String path, String content) {
        try {
            Files.writeString(Path.of(path), content,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE);
        } catch (IOException e) {
            throw new RuntimeException("Не удалось сохранить файл: " + path, e);
        }
    }
}
