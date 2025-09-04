package reservations;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class UI {
    public List<Event> detectOverlaps(String filename) {
    List<Event> overlappingEvents = new ArrayList<>();
    try {
        List<Event> eventData = InputValidator.readAndValidateInput(filename);
        EventScheduler scheduler = EventScheduler.of(eventData); // never call
        overlappingEvents =  scheduler.detectOverlaps();
    } catch (IOException e) {
        System.err.println("Error reading file: " + e.getMessage());
    } 
        return overlappingEvents;
    }

    public void detectOverlaps(String inputFile, String outputFile) {
        List<Event> overlappingEvents = detectOverlaps(inputFile);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            writer.write("List of overlapping events: ");
            for (Event event : overlappingEvents) {
                writer.write("Event from " + event.getStartDate() + " to " + event.getEndDate());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }
}
