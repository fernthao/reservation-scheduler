package reservations;

import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Before;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class UITest {
    private static final String VALID_INPUT_FILE = "valid_input.txt";
    private static final String INVALID_INPUT_FILE = "invalid_input.txt";
    private static final String OUTPUT_FILE = "output.txt";

    @Before
    public void setUp() throws IOException {
        // Create a valid input file
        try (FileWriter writer = new FileWriter(VALID_INPUT_FILE)) {
            writer.write("3\n1 5\n6 10\n4 7\n");
        }
        // Create an invalid input file
        try (FileWriter writer = new FileWriter(INVALID_INPUT_FILE)) {
            writer.write("abc\nxyz\n1,2\n");
        }
    }

    @Test
    public void testDetectOverlaps_ValidInput() {
        UI ui = new UI();
        List<Event> overlaps = ui.detectOverlaps(VALID_INPUT_FILE);
        assertFalse(overlaps.isEmpty());
    }

    @Test
    public void testDetectOverlaps_InvalidInput() {
        UI ui = new UI();
        List<Event> overlaps = ui.detectOverlaps(INVALID_INPUT_FILE);
        assertTrue(overlaps.isEmpty());
    }

    @Test
    public void testDetectOverlaps_FileNotFound() {
        UI ui = new UI();
        List<Event> overlaps = ui.detectOverlaps("non_existent_file.txt");
        assertTrue(overlaps.isEmpty());
    }

    @Test
    public void testDetectOverlaps_OutputFile() throws IOException {
        UI ui = new UI();
        ui.detectOverlaps(VALID_INPUT_FILE, OUTPUT_FILE);
        assertTrue(Files.exists(Path.of(OUTPUT_FILE)));
    }
}
