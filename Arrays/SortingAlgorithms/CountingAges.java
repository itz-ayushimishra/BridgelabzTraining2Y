package Arrays.SortingAlgorithms;

import java.util.Scanner;

public class CountingAges {
    public static int[] countingSort(int[] ages) {
        int minimumAge = 10;
        int maximumAge = 18;
        int[] count = new int[maximumAge - minimumAge + 1];

        for (int age : ages) {
            count[age - minimumAge]++;
        }

        for (int i = 1; i < count.length; i++) {
            count[i] += count[i - 1];
        }

        int[] output = new int[ages.length];

        for (int i = ages.length - 1; i >= 0; i--) {
            int countIndex = ages[i] - minimumAge;
            output[count[countIndex] - 1] = ages[i];
            count[countIndex]--;
        }

        return output;
    }

    public static void display(int[] array) {
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = input.nextInt();

        int[] ages = new int[n];

        System.out.println("Enter student ages from 10 to 18:");
        for (int i = 0; i < n; i++) {
            int age = input.nextInt();

            while (age < 10 || age > 18) {
                System.out.print("Age must be between 10 and 18. Enter again: ");
                age = input.nextInt();
            }

            ages[i] = age;
        }

        int[] sortedAges = countingSort(ages);

        System.out.println("Student ages in ascending order:");
        display(sortedAges);

        input.close();
    }
}
