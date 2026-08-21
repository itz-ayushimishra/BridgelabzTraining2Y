import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ByteToCharacter {
    public static void readCharacters(String fileName) {
        try (FileInputStream stream = new FileInputStream(fileName);
             InputStreamReader reader =
                     new InputStreamReader(stream, StandardCharsets.UTF_8);
             BufferedReader bufferedReader = new BufferedReader(reader)) {

            String line;

            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter UTF-8 file path: ");
        String fileName = input.nextLine();

        readCharacters(fileName);
        input.close();
    }
}
