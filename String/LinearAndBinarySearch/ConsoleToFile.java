import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;

public class ConsoleToFile {
    public static void main(String[] args) {
        try (InputStreamReader reader = new InputStreamReader(System.in);
             BufferedReader input = new BufferedReader(reader)) {

            System.out.print("Enter output file path: ");
            String fileName = input.readLine();

            try (FileWriter writer = new FileWriter(fileName)) {
                System.out.println("Enter text. Type exit to stop.");

                while (true) {
                    String line = input.readLine();

                    if (line.equalsIgnoreCase("exit")) {
                        break;
                    }

                    writer.write(line);
                    writer.write(System.lineSeparator());
                }
            }

            System.out.println("Input saved successfully.");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
