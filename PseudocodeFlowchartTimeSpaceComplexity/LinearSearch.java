package PseudocodeFlowchartTimeSpaceComplexity;

import java.util.Scanner;

public class LinearSearch {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] nums = {8, 61, 2, 3, 4, 0};

        System.out.print("Enter the target element: ");
        int target = scanner.nextInt();

        int index = linearSearch(nums, target);

        if (index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found");
        }

        scanner.close();
    }

    public static int linearSearch(int[] nums, int target) {

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == target) {
                return i;
            }
        }

        return -1;
    }
}
