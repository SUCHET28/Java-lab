import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileImport {

    public static void main(String[] args) {

        String fileName = "marks.txt";

        int total = 0;
        int count = 0;

        try (BufferedReader br =
                 new BufferedReader(new FileReader(fileName))) {

            String line;

            System.out.println("Reading marks from file...\n");

            while ((line = br.readLine()) != null) {

                try {
                    int mark = Integer.parseInt(line.trim());

                    if (mark < 0 || mark > 100) {
                        System.out.println(
                            "Invalid mark: " + mark +
                            " (Marks must be between 0 and 100)"
                        );
                        continue;
                    }

                    System.out.println("Valid mark: " + mark);

                    total += mark;
                    count++;

                } catch (NumberFormatException e) {
                    System.out.println(
                        "Invalid number format: " + line
                    );
                }
            }

            if (count > 0) {
                double average = (double) total / count;

                System.out.println("\nTotal valid marks: " + count);
                System.out.println("Sum of marks: " + total);
                System.out.println("Average marks: " + average);
            } else {
                System.out.println("No valid marks found.");
            }

        } catch (IOException e) {
            System.out.println(
                "File error: Unable to read " + fileName
            );
        }
    }
}