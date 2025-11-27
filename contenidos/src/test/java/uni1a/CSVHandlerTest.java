package uni1a;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class CSVHandlerTest {
    @Test
    public void testWriteAndReadLines() throws IOException {
        String path = "./test_lines.tmp";
        List<String> lines = java.util.Arrays.asList("a","b","c");
        CSVHandler.writeLines(path, lines);
        List<String> read = CSVHandler.readLines(path);
        assertEquals(3, read.size());
        Files.deleteIfExists(Paths.get(path));
    }
}
