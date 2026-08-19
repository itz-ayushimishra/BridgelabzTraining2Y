package PseudocodeFlowchartTimeSpaceComplexity;

import java.util.Arrays;

public class MergeSort {

    public static void main(String[] args) {

        int[] nums = {8, 61, 2, 3, 4, 0};

        System.out.println("Original array: " + Arrays.toString(nums));

        mergeSort(nums, 0, nums.length - 1);

        System.out.println("Sorted array: " + Arrays.toString(nums));
    }

    public static void mergeSort(int[] nums, int left, int right) {

        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;

        // Divide left half
        mergeSort(nums, left, mid);

        // Divide right half
        mergeSort(nums, mid + 1, right);

        // Merge both halves
        merge(nums, left, mid, right);
    }

    public static void merge(int[] nums, int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];

        // Copy elements into left array
        for (int i = 0; i < n1; i++) {
            leftArray[i] = nums[left + i];
        }

        // Copy elements into right array
        for (int i = 0; i < n2; i++) {
            rightArray[i] = nums[mid + 1 + i];
        }

        int i = 0;
        int j = 0;
        int k = left;

        // Merge the two arrays
        while (i < n1 && j < n2) {

            if (leftArray[i] <= rightArray[j]) {
                nums[k] = leftArray[i];
                i++;
            } else {
                nums[k] = rightArray[j];
                j++;
            }

            k++;
        }

        // Copy remaining elements from left array
        while (i < n1) {
            nums[k] = leftArray[i];
            i++;
            k++;
        }

        // Copy remaining elements from right array
        while (j < n2) {
            nums[k] = rightArray[j];
            j++;
            k++;
        }
    }
}
/*Best Case: O(n log n)
Average Case: O(n log n)
Worst Case: O(n log n)
Auxiliary Space: O(n)*/