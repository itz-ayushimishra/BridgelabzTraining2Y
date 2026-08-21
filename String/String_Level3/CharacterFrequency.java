import java.util.Scanner;

public class CharacterFrequency {
    public static String[][] findFrequency(String text) {
        int[] frequency = new int[256];
        boolean[] added = new boolean[256];
        int uniqueCount = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch < 256) {
                frequency[ch]++;
            }
        }

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch < 256 && !added[ch]) {
                uniqueCount++;
                added[ch] = true;
            }
        }

        String[][] result = new String[uniqueCount][2];
        added = new boolean[256];
        int index = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch < 256 && !added[ch]) {
                result[index][0] = String.valueOf(ch);
                result[index][1] = String.valueOf(frequency[ch]);
                added[ch] = true;
                index++;
            }
        }

        return result;
    }

    public static void display(String[][] result) {
        System.out.printf("%-15s %-10s%n", "Character", "Frequency");
        System.out.println("-------------------------");

        for (String[] row : result) {
            String character = row[0].equals(" ") ? "[space]" : row[0];
            System.out.printf("%-15s %-10s%n", character, row[1]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = input.nextLine();

        display(findFrequency(text));

        input.close();
    }
}
