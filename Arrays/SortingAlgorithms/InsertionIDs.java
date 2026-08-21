package Arrays.SortingAlgorithms;

import java.util.Scanner;

public class InsertionIDs {
    public static void insertionSort(int[] ids) {
        for (int i = 1; i < ids.length; i++) {
            int current = ids[i];
            int j = i - 1;

            while (j >= 0 && ids[j] > current) {
                ids[j + 1] = ids[j];
                j--;
            }

            ids[j + 1] = current;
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

        System.out.print("Enter number of employees: ");
        int n = input.nextInt();

        int[] ids = new int[n];

        System.out.println("Enter employee IDs:");
        for (int i = 0; i < n; i++) {
            ids[i] = input.nextInt();
        }

        insertionSort(ids);

        System.out.println("Employee IDs in ascending order:");
        display(ids);

        input.close();
    }
}
