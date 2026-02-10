import javax.swing.*;
import java.io.*;
import java.util.*;

public class ShortLister {

    public static void main(String[] args) {
        // Create file chooser
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select a text file");

        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();
            System.out.println("Selected file: " + selectedFile.getName());
            System.out.println("=" + "=".repeat(50));

            // Create filter
            Filter shortWordFilter = new ShortWordFilter();

            // Read file and filter words
            try (Scanner scanner = new Scanner(selectedFile)) {
                System.out.println("Short words (length < 5):");
                System.out.println("-".repeat(50));

                int shortWordCount = 0;
                int totalWordCount = 0;

                while (scanner.hasNext()) {
                    String word = scanner.next();
                    // Remove punctuation for cleaner display
                    word = word.replaceAll("[^a-zA-Z]", "");

                    if (!word.isEmpty()) {
                        totalWordCount++;
                        if (shortWordFilter.accept(word)) {
                            System.out.println(word + " (length: " + word.length() + ")");
                            shortWordCount++;
                        }
                    }
                }

                System.out.println("=" + "=".repeat(50));
                System.out.println("Total words: " + totalWordCount);
                System.out.println("Short words found: " + shortWordCount);

            } catch (FileNotFoundException e) {
                System.err.println("Error: File not found - " + e.getMessage());
            }
        } else {
            System.out.println("No file selected. Exiting.");
        }
    }
}