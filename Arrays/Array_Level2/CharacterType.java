import java.util.Scanner;

public class CharacterType {

    public static String checkCharacter(char ch) {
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
            result[i][1] = checkCharacter(text.charAt(i));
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

        System.out.print("Enter a string: ");
        String text = input.nextLine();

        String[][] data = findCharacterTypes(text);
        display(data);

        input.close();
    }
}
