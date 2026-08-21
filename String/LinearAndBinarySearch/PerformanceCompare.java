import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class PerformanceCompare {
    public static long builderTime(int count) {
        StringBuilder builder = new StringBuilder();
        long start = System.nanoTime();

        for (int i = 0; i < count; i++) {
            builder.append("hello");
        }

        return System.nanoTime() - start;
    }

    public static long bufferTime(int count) {
        StringBuffer buffer = new StringBuffer();
        long start = System.nanoTime();

        for (int i = 0; i < count; i++) {
            buffer.append("hello");
        }

        return System.nanoTime() - start;
    }

    public static long countWords(BufferedReader reader) throws IOException {
        long count = 0;
        String line;

        while ((line = reader.readLine()) != null) {
            line = line.trim();

            if (!line.isEmpty()) {
                count += line.split("\\s+").length;
            }
        }

        return count;
    }

    public static long[] testFileReader(String fileName) throws IOException {
        long start = System.nanoTime();
        long words;

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {
            words = countWords(reader);
        }

        return new long[] {words, System.nanoTime() - start};
    }

    public static long[] testInputStreamReader(String fileName)
            throws IOException {

        long start = System.nanoTime();
        long words;

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        new FileInputStream(fileName),
                        StandardCharsets.UTF_8))) {

            words = countWords(reader);
        }

        return new long[] {words, System.nanoTime() - start};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int count = 1_000_000;

        System.out.println("StringBuilder: "
                + builderTime(count) + " ns");
        System.out.println("StringBuffer:  "
                + bufferTime(count) + " ns");

        System.out.print("Enter large text file path: ");
        String fileName = input.nextLine();

        try {
            long[] fileReaderResult = testFileReader(fileName);
            long[] streamReaderResult = testInputStreamReader(fileName);

            System.out.println("\nFileReader word count: "
                    + fileReaderResult[0]);
            System.out.println("FileReader time: "
                    + fileReaderResult[1] + " ns");

            System.out.println("\nInputStreamReader word count: "
                    + streamReaderResult[0]);
            System.out.println("InputStreamReader time: "
                    + streamReaderResult[1] + " ns");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        input.close();
    }
}
