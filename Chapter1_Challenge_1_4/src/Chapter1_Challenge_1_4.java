import java.io.*;

public class Chapter1_Challenge_1_4 {
    public static void main(String[] args) {
        BufferedReader reader = null;

        try {
            // Try to open config.txt
            reader = new BufferedReader(new FileReader("config.txt"));

            // Read the first line: expected to be a number
            String numberLine = reader.readLine();
            if (numberLine == null) {
                throw new NullPointerException("Missing number line in config.txt");
            }
            int number = Integer.parseInt(numberLine);
            System.out.println("Number from config: " + number);

            // Read the second line: expected to be a file path
            String filePathLine = reader.readLine();
            if (filePathLine == null) {
                throw new NullPointerException("Missing file path line in config.txt");
            }
            System.out.println("File path from config: " + filePathLine);

        } catch (FileNotFoundException e) {
            System.out.println("Error: config.txt file not found.");
        } catch (IOException e) {
            System.out.println("Error: An I/O error occurred while reading config.txt.");
        } catch (NumberFormatException e) {
            System.out.println("Error: The first line is not a valid number.");
        } catch (NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            // Close the reader safely
            try {
                if (reader != null) {
                    reader.close();
                }
            } catch (IOException e) {
                System.out.println("Error: Failed to close the file reader.");
            }
        }
    }
}
