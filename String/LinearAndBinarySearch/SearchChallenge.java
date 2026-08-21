import java.util.Arrays;
import java.util.Scanner;

public class SearchChallenge {
    public static int firstMissingPositive(int[] array) {
        int n = array.length;
        boolean[] present = new boolean[n + 2];

        for (int value : array) {
            if (value > 0 && value <= n + 1) {
                present[value] = true;
            }
        }

        for (int i = 1; i <= n + 1; i++) {
            if (!present[i]) {
                return i;
            }
        }

        return n + 1;
    }

    public static int binarySearch(int[] array, int target) {
        int left = 0;
        int right = array.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (array[mid] == target) {
                return mid;
            } else if (array[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of integers: ");
        int n = input.nextInt();

        int[] array = new int[n];

        System.out.println("Enter integers:");
        for (int i = 0; i < n; i++) {
            array[i] = input.nextInt();
        }

        System.out.println("First missing positive integer: "
                + firstMissingPositive(array));

        System.out.print("Enter target for binary search: ");
        int target = input.nextInt();

        int[] sorted = Arrays.copyOf(array, array.length);
        Arrays.sort(sorted);

        System.out.println("Sorted array: " + Arrays.toString(sorted));
        System.out.println("Target index in sorted array: "
                + binarySearch(sorted, target));

        input.close();
    }
}
