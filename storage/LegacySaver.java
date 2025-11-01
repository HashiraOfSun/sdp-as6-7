package editor.storage;

import java.io.FileOutputStream;
import java.io.IOException;

public class LegacySaver {
    public void writeBytes(String file, byte[] bytes) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(file)) {
            fos.write(bytes);
        }
    }
}
