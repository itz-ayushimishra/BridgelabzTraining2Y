import java.util.Scanner;

public class QuickProductPrices {
    public static void quickSort(double[] prices, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(prices, low, high);

            quickSort(prices, low, pivotIndex - 1);
            quickSort(prices, pivotIndex + 1, high);
        }
    }

    public static int partition(double[] prices, int low, int high) {
        double pivot = prices[high];
        int smallerIndex = low - 1;

        for (int i = low; i < high; i++) {
            if (prices[i] <= pivot) {
                smallerIndex++;

                double temp = prices[smallerIndex];
                prices[smallerIndex] = prices[i];
                prices[i] = temp;
            }
        }

        double temp = prices[smallerIndex + 1];
        prices[smallerIndex + 1] = prices[high];
        prices[high] = temp;

        return smallerIndex + 1;
    }

    public static void display(double[] prices) {
        for (double price : prices) {
            System.out.printf("%.2f ", price);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of products: ");
        int n = input.nextInt();

        double[] prices = new double[n];

        System.out.println("Enter product prices:");
        for (int i = 0; i < n; i++) {
            prices[i] = input.nextDouble();
        }

        quickSort(prices, 0, prices.length - 1);

        System.out.println("Product prices in ascending order:");
        display(prices);

        input.close();
    }
}
