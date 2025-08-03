package utilities;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Utilities {
    public static String loadQuery(String fileName) {
        try {
            return new String(Files.readAllBytes(Paths.get("src/test/java/resources/" + fileName)));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load SQL file: " + fileName, e);
        }
    }
}
