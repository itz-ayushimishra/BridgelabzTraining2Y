import java.util.Scanner;

public class UniqueFrequency {
    public static char[] uniqueCharacters(String text) {
        char[] temp = new char[text.length()];
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            boolean unique = true;

            for (int j = 0; j < i; j++) {
                if (text.charAt(i) == text.charAt(j)) {
                    unique = false;
                    break;
                }
            }

            if (unique) {
                temp[count++] = text.charAt(i);
            }
        }

        char[] result = new char[count];

        for (int i = 0; i < count; i++) {
            result[i] = temp[i];
        }

        return result;
    }

    public static String[][] findFrequency(String text) {
        int[] frequency = new int[256];

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch < 256) {
                frequency[ch]++;
            }
        }

        char[] unique = uniqueCharacters(text);
        String[][] result = new String[unique.length][2];

        for (int i = 0; i < unique.length; i++) {
            result[i][0] = String.valueOf(unique[i]);

            if (unique[i] < 256) {
                result[i][1] = String.valueOf(frequency[unique[i]]);
            } else {
                int count = 0;

                for (int j = 0; j < text.length(); j++) {
                    if (text.charAt(j) == unique[i]) {
                        count++;
                    }
                }

                result[i][1] = String.valueOf(count);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = input.nextLine();

        String[][] result = findFrequency(text);

        System.out.printf("%-15s %-10s%n", "Character", "Frequency");
        System.out.println("-------------------------");

        for (String[] row : result) {
            String character = row[0].equals(" ") ? "[space]" : row[0];
            System.out.printf("%-15s %-10s%n", character, row[1]);
        }

        input.close();
    }
}
