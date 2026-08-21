import java.util.Scanner;

public class MergeBookPrices {
    public static void mergeSort(double[] prices, int left, int right) {
        if (left < right) {
            int middle = left + (right - left) / 2;

            mergeSort(prices, left, middle);
            mergeSort(prices, middle + 1, right);
            merge(prices, left, middle, right);
        }
    }

    public static void merge(double[] prices, int left, int middle, int right) {
        int firstSize = middle - left + 1;
        int secondSize = right - middle;

        double[] first = new double[firstSize];
        double[] second = new double[secondSize];

        for (int i = 0; i < firstSize; i++) {
            first[i] = prices[left + i];
        }

        for (int i = 0; i < secondSize; i++) {
            second[i] = prices[middle + 1 + i];
        }

        int i = 0;
        int j = 0;
        int k = left;

        while (i < firstSize && j < secondSize) {
            if (first[i] <= second[j]) {
                prices[k++] = first[i++];
            } else {
                prices[k++] = second[j++];
            }
        }

        while (i < firstSize) {
            prices[k++] = first[i++];
        }

        while (j < secondSize) {
            prices[k++] = second[j++];
        }
    }

    public static void display(double[] prices) {
        for (double price : prices) {
            System.out.printf("%.2f ", price);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of books: ");
        int n = input.nextInt();

        double[] prices = new double[n];

        System.out.println("Enter book prices:");
        for (int i = 0; i < n; i++) {
            prices[i] = input.nextDouble();
        }

        mergeSort(prices, 0, prices.length - 1);

        System.out.println("Book prices in ascending order:");
        display(prices);

        input.close();
    }
}
