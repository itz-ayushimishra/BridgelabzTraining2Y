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
        boolean inWord = false;

        for (int i = 0; i < length; i++) {
            char ch = text.charAt(i);

            if (ch != ' ' && !inWord) {
                wordCount++;
                inWord = true;
            } else if (ch == ' ') {
                inWord = false;
            }
        }

        int[] starts = new int[wordCount];
        int[] ends = new int[wordCount];

        int wordIndex = 0;
        inWord = false;

        for (int i = 0; i < length; i++) {
            char ch = text.charAt(i);

            if (ch != ' ' && !inWord) {
                starts[wordIndex] = i;
                inWord = true;
            }

            if (inWord && (i == length - 1 || text.charAt(i + 1) == ' ')) {
                ends[wordIndex] = i + 1;
                wordIndex++;
                inWord = false;
            }
        }

        String[] words = new String[wordCount];

        for (int i = 0; i < wordCount; i++) {
            String word = "";

            for (int j = starts[i]; j < ends[i]; j++) {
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

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = input.nextLine();

        String[] customWords = splitWords(text);

        String trimmed = text.trim();
        String[] builtInWords =
                trimmed.isEmpty() ? new String[0] : trimmed.split(" +");

        System.out.println("\nCustom split:");
        for (String word : customWords) {
            System.out.println(word);
        }

        System.out.println("\nBuilt-in split:");
        for (String word : builtInWords) {
            System.out.println(word);
        }

        System.out.println("\nBoth results match: "
                + compareArrays(customWords, builtInWords));

        input.close();
    }
}
