import java.util.Scanner;

public class CharacterType {
    public static String getCharacterType(char ch) {
        if (ch >= 'A' && ch <= 'Z') {
            ch = (char) (ch + 32);
        }

        if (ch >= 'a' && ch <= 'z') {
            if (ch == 'a' || ch == 'e' || ch == 'i'
                    || ch == 'o' || ch == 'u') {
                return "Vowel";
            }

            return "Consonant";
        }

        return "Not a Letter";
    }

    public static String[][] findCharacterTypes(String text) {
        String[][] result = new String[text.length()][2];

        for (int i = 0; i < text.length(); i++) {
            result[i][0] = String.valueOf(text.charAt(i));
            result[i][1] = getCharacterType(text.charAt(i));
        }

        return result;
    }

    public static void display(String[][] data) {
        System.out.printf("%-15s %-15s%n", "Character", "Type");
        System.out.println("------------------------------");

        for (String[] row : data) {
            String character = row[0].equals(" ") ? "[space]" : row[0];
            System.out.printf("%-15s %-15s%n", character, row[1]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = input.nextLine();

        String[][] result = findCharacterTypes(text);
        display(result);

        input.close();
    }
}
