import java.util.Scanner;

public class StringCharacters {
    public static char[] getCharacters(String text) {
        char[] characters = new char[text.length()];

        for (int i = 0; i < text.length(); i++) {
            characters[i] = text.charAt(i);
        }
        return characters;
    }

    public static boolean compareArrays(char[] first, char[] second) {
        if (first.length != second.length) {
            return false;
        }

        for (int i = 0; i < first.length; i++) {
            if (first[i] != second[i]) {
                return false;
            }
        }
        return true;
    }

    public static void display(char[] characters) {
        for (char ch : characters) {
            System.out.print(ch + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = input.next();

        char[] customCharacters = getCharacters(text);
        char[] builtInCharacters = text.toCharArray();

        System.out.print("Custom characters: ");
        display(customCharacters);

        System.out.print("toCharArray() characters: ");
        display(builtInCharacters);

        System.out.println("Both arrays match: "
                + compareArrays(customCharacters, builtInCharacters));

        input.close();
    }
}
