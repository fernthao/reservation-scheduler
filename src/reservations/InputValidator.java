package reservations;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Barricade layer
public class InputValidator {
    private static final Logger logger = Logger.getLogger(InputValidator.class.getName());

    // IOException is handled at the caller method
    public static List<Event> readAndValidateInput(String filename) throws IOException {
        // TODO Call scheduler here, so don't call it in UI
        List<Event> validEvents = new ArrayList<>();
        // try-with-resources statement for automatic closing of reader
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int eventCount = -1;
            int lineNum = 1;

            // Attempt to read event count
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.matches("\\d+")) {
                    eventCount = Integer.parseInt(line);
                    break;
                } else {
                    logger.warning("Invalid input, skipping line " + lineNum + "\nContent: " + line);
                    lineNum++;
                }
            }

            // Unable to read a valid event count
            if (eventCount == -1) {
                logger.warning("Reached end of file. No valid event count found.");
                return new ArrayList<>();
            }

            // Attempt to read event start and end date
            int count = 0;
            while ((line = reader.readLine()) != null) {
                List<Integer> numbers = new ArrayList<>();
                
                // Match every number found, add to an array
                Matcher matcher = Pattern.compile("\\d+").matcher(line);
                while (matcher.find()) {
                    numbers.add(Integer.parseInt(matcher.group()));
                }
                
                // Skip this line, continue evaluating the next line
                if (numbers.size() < 2) {
                    logger.warning("Invalid format (not enough dates) : " + line);
                    continue; 
                }
                else if (numbers.size() > 2) {
                    logger.warning("Invalid format. Used the first two dates. Entered : " + line);
                    // Use the first two dates 
                }
                
                int start = numbers.get(0);
                int end = numbers.get(1);

                // Swapping dates
                if (start > end) {
                    logger.warning("Start date greater than end date. Swapping values: " + start + " > " + end);
                    int temp = start;
                    start = end;
                    end = temp;
                }
                
                // Substitute with closes valid values
                if (start < 1) {
                    start = 1;
                    logger.warning("Faulty input start date: " + line + " | Substituted start date: " + start);
                } 
                if (end > 366) {
                    end = 366;
                    logger.warning("Faulty input end date: " + line + " | Substituted end date: " + end);
                }
                
                // Add cleaned input
                validEvents.add(Event.of(start, end));
                count++;
            }
            // Verify count
            if (count != eventCount) {
                logger.warning("Mismatch in declared and actual event count. Declared: " + eventCount + ". Actual: " + count + "\nProceeded with actual count.");
            }
        } 
        return validEvents;
    }
}
