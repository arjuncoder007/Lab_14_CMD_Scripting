import javax.swing.JFileChooser;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

/**
 * Reads a user-specified text file and prints a summary report.
 * Can accept filename as command-line argument or use JFileChooser.
 */
public class FileScan {

    public static void main(String[] args) {
        File selectedFile = null;

        // Check if a command-line argument was provided
        if (args.length > 0) {
            // Use the first argument as the filename
            selectedFile = new File(args[0]);

            // Verify the file exists
            if (!selectedFile.exists()) {
                System.out.println("Error: File '" + args[0] + "' not found.");
                System.out.println("Please check the filename and try again.");
                return;
            }

            System.out.println("Using command-line argument: " + args[0]);

        } else {
            // No argument provided, use JFileChooser
            System.out.println("No command-line argument provided. Launching file chooser...");
            JFileChooser chooser = new JFileChooser();
            chooser.setCurrentDirectory(new File("./src/"));

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
            } else {
                System.out.println("No file selected. Program terminated.");
                return;
            }
        }

        // Process the selected file
        processFile(selectedFile);
    }

    /**
     * Processes the file and generates the summary report.
     */
    private static void processFile(File selectedFile) {
        String line;
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try {
            Scanner in = new Scanner(selectedFile);

            System.out.println("\nProcessing File: " + selectedFile.getName());
            System.out.println("==========================================");

            // Read the file line by line
            while (in.hasNextLine()) {
                line = in.nextLine();
                System.out.println(line);

                lineCount++;
                charCount += line.length();

                // Count words
                if (!line.trim().isEmpty()) {
                    String[] words = line.split("\\s+");
                    wordCount += words.length;
                }
            }
            in.close();

            System.out.println("==========================================");
            printSummaryReport(selectedFile.getName(), lineCount, wordCount, charCount);

        } catch (IOException e) {
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
        }
    }

    /**
     * Prints the required summary report of the processed file.
     */
    private static void printSummaryReport(String fileName, int lines, int words, int chars) {
        System.out.println("\n*** File Summary Report ***");
        System.out.println("File Name: " + fileName);
        System.out.println("Number of Lines: " + lines);
        System.out.println("Number of Words: " + words);
        System.out.println("Number of Characters: " + chars);
        System.out.println("***************************");
    }
}