import java.util.Scanner;

public class AnagramCheck {
    public static boolean areAnagrams(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }

        int[] firstFrequency = new int[256];
        int[] secondFrequency = new int[256];

        for (int i = 0; i < first.length(); i++) {
            char firstChar = first.charAt(i);
            char secondChar = second.charAt(i);

            if (firstChar >= 256 || secondChar >= 256) {
                return false;
            }

            firstFrequency[firstChar]++;
            secondFrequency[secondChar]++;
        }

        for (int i = 0; i < 256; i++) {
            if (firstFrequency[i] != secondFrequency[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first text: ");
        String first = input.nextLine();

        System.out.print("Enter second text: ");
        String second = input.nextLine();

        if (areAnagrams(first, second)) {
            System.out.println("The texts are anagrams.");
        } else {
            System.out.println("The texts are not anagrams.");
        }

        input.close();
    }
}
