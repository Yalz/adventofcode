package common;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public class FileReader {
    public static List<String> getFileInput(String path) throws IOException {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        Objects.requireNonNull(
                                FileReader.class.getClassLoader().getResourceAsStream(path),
                                "Resource not found: " + path
                        )
                ))) {
            return reader.lines().toList();
        }
    }
}
