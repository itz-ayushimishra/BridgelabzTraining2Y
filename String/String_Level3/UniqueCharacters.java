import java.util.Scanner;

public class UniqueCharacters {
    public static int findLength(String text) {
        int count = 0;

        while (true) {
            try {
                text.charAt(count);
                count++;
            } catch (StringIndexOutOfBoundsException e) {
                return count;
            }
        }
    }

    public static char[] findUniqueCharacters(String text) {
        int length = findLength(text);
        char[] temp = new char[length];
        int uniqueCount = 0;

        for (int i = 0; i < length; i++) {
            char current = text.charAt(i);
            boolean unique = true;

            for (int j = 0; j < i; j++) {
                if (current == text.charAt(j)) {
                    unique = false;
                    break;
                }
            }

            if (unique) {
                temp[uniqueCount++] = current;
            }
        }

        char[] result = new char[uniqueCount];

        for (int i = 0; i < uniqueCount; i++) {
            result[i] = temp[i];
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = input.nextLine();

        char[] unique = findUniqueCharacters(text);

        System.out.println("Unique characters:");
        for (char ch : unique) {
            System.out.print(ch + " ");
        }
        System.out.println();

        input.close();
    }
}
