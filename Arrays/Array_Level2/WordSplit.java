import java.util.Scanner;

public class WordSplit {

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

    public static String[] splitWords(String text) {
        int length = findLength(text);
        int wordCount = 0;
        boolean insideWord = false;

        for (int i = 0; i < length; i++) {
            if (text.charAt(i) != ' ' && !insideWord) {
                wordCount++;
                insideWord = true;
            } else if (text.charAt(i) == ' ') {
                insideWord = false;
            }
        }

        int[] startIndexes = new int[wordCount];
        int[] endIndexes = new int[wordCount];

        int wordIndex = 0;
        insideWord = false;

        for (int i = 0; i < length; i++) {
            if (text.charAt(i) != ' ' && !insideWord) {
                startIndexes[wordIndex] = i;
                insideWord = true;
            }

            if (insideWord && (i == length - 1 || text.charAt(i + 1) == ' ')) {
                endIndexes[wordIndex] = i + 1;
                wordIndex++;
                insideWord = false;
            }
        }

        String[] words = new String[wordCount];

        for (int i = 0; i < wordCount; i++) {
            String word = "";

            for (int j = startIndexes[i]; j < endIndexes[i]; j++) {
                word += text.charAt(j);
            }

            words[i] = word;
        }

        return words;
    }

    public static boolean compareArrays(String[] first, String[] second) {
        if (first.length != second.length) {
            return false;
        }

        for (int i = 0; i < first.length; i++) {
            if (!first[i].equals(second[i])) {
                return false;
            }
        }

        return true;
    }

    public static void display(String[] words) {
        for (String word : words) {
            System.out.println(word);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = input.nextLine();

        String[] customWords = splitWords(text);
        String trimmed = text.trim();
        String[] builtInWords = trimmed.isEmpty() ? new String[0] : trimmed.split(" +");

        System.out.println("\nWords using custom method:");
        display(customWords);

        System.out.println("\nWords using split():");
        display(builtInWords);

        System.out.println("\nBoth arrays are equal: "
                + compareArrays(customWords, builtInWords));

        input.close();
    }
}
