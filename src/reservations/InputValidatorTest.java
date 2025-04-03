package reservations;

import org.junit.Test;
import org.junit.Before;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import static org.junit.Assert.*;

public class InputValidatorTest {
    private static final String TEST_FILE = "test_input.txt";

    @Before
    public void setUp() throws IOException {
        try (FileWriter writer = new FileWriter(TEST_FILE)) {
            writer.write("3\n");
            writer.write("10 20\n");
            writer.write("25 15\n"); // Should be swapped
            writer.write("0 45"); // Should be corrected
            writer.write("400 5\n"); // Should be corrected
            writer.write("abc 50 xyz 100\n"); // Extract 50, 100
            writer.write("12 30 45"); // Extract first two
            writer.write("hjhjhj"); // Not enough dates
            writer.write("bad data\n"); // Should be ignored
        }
    }

    @Test
    public void testReadAndValidateInput() throws IOException {
        List<Event> events = InputValidator.readAndValidateInput(TEST_FILE);
        assertEquals(6, events.size());
        
        assertEquals(10, events.get(0).getStartDate());
        assertEquals(20, events.get(0).getEndDate());
        
        assertEquals(15, events.get(1).getStartDate()); // Swapped
        assertEquals(25, events.get(1).getEndDate());
        
        assertEquals(1, events.get(2).getStartDate()); // Corrected
        assertEquals(45, events.get(2).getEndDate());

        assertEquals(5, events.get(3).getStartDate()); // Corrected
        assertEquals(366, events.get(3).getEndDate());

        assertEquals(50, events.get(4).getStartDate()); // Extracted
        assertEquals(100, events.get(4).getEndDate());

        assertEquals(12, events.get(5).getStartDate()); // Extracted
        assertEquals(30, events.get(5).getEndDate());
    }

    @Test
    public void testInvalidFileHandling() {
        try {
            InputValidator.readAndValidateInput("non_existent.txt");
            fail("Expected IOException");
        } catch (IOException e) {
            assertTrue(e.getMessage().contains("non_existent.txt"));
        }
    }
}
