import java.util.Scanner;

public class FirstNegative {
    public static int findFirstNegative(int[] array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] < 0) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = input.nextInt();

        int[] array = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            array[i] = input.nextInt();
        }

        int index = findFirstNegative(array);

        if (index == -1) {
            System.out.println("No negative number found.");
        } else {
            System.out.println("First negative number: " + array[index]);
            System.out.println("Index: " + index);
        }

        input.close();
    }
}
