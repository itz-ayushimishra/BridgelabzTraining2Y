import java.util.Scanner;

public class SentenceSearch {
    public static String findSentence(String[] sentences, String word) {
        for (String sentence : sentences) {
            if (sentence.contains(word)) {
                return sentence;
            }
        }

        return "Not Found";
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of sentences: ");
        int n = input.nextInt();
        input.nextLine();

        String[] sentences = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Sentence " + (i + 1) + ": ");
            sentences[i] = input.nextLine();
        }

        System.out.print("Enter word to search: ");
        String word = input.nextLine();

        System.out.println("Result: " + findSentence(sentences, word));
        input.close();
    }
}
