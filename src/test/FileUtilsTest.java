package test;

import main.FileUtils;
import org.junit.jupiter.api.Test;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class FileUtilsTest {
    @Test
    public void testReadExisting() throws Exception {
        Path tmp = Files.createTempFile("sample", ".txt");
        Files.writeString(tmp, "a\nb\n");
        List<String> lines = FileUtils.readTextFileLines(tmp.toString());
        assertEquals(List.of("a","b"), lines);
    }

    @Test
    public void testReadMissing() {
        List<String> lines = FileUtils.readTextFileLines("no_such.txt");
        assertTrue(lines.isEmpty());
    }
}