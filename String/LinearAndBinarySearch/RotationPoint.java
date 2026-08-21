import java.util.Scanner;

public class RotationPoint {
    public static int findRotationPoint(int[] array) {
        if (array.length == 0) {
            return -1;
        }

        int left = 0;
        int right = array.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (array[mid] > array[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = input.nextInt();

        int[] array = new int[n];

        System.out.println("Enter rotated sorted array:");
        for (int i = 0; i < n; i++) {
            array[i] = input.nextInt();
        }

        int index = findRotationPoint(array);

        if (index == -1) {
            System.out.println("Array is empty.");
        } else {
            System.out.println("Rotation point index: " + index);
            System.out.println("Smallest element: " + array[index]);
        }

        input.close();
    }
}
