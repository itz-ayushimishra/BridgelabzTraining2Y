package Arrays.SortingAlgorithms;

import java.util.Scanner;

public class SelectionScores {
    public static void selectionSort(int[] scores) {
        for (int i = 0; i < scores.length - 1; i++) {
            int minimumIndex = i;

            for (int j = i + 1; j < scores.length; j++) {
                if (scores[j] < scores[minimumIndex]) {
                    minimumIndex = j;
                }
            }

            int temp = scores[i];
            scores[i] = scores[minimumIndex];
            scores[minimumIndex] = temp;
        }
    }

    public static void display(int[] array) {
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of exam scores: ");
        int n = input.nextInt();

        int[] scores = new int[n];

        System.out.println("Enter exam scores:");
        for (int i = 0; i < n; i++) {
            scores[i] = input.nextInt();
        }

        selectionSort(scores);

        System.out.println("Exam scores in ascending order:");
        display(scores);

        input.close();
    }
}
