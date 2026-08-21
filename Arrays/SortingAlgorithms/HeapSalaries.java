import java.util.Scanner;

public class HeapSalaries {
    public static void heapSort(double[] salaries) {
        int n = salaries.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(salaries, n, i);
        }

        for (int i = n - 1; i > 0; i--) {
            double temp = salaries[0];
            salaries[0] = salaries[i];
            salaries[i] = temp;

            heapify(salaries, i, 0);
        }
    }

    public static void heapify(double[] salaries, int size, int root) {
        int largest = root;
        int leftChild = 2 * root + 1;
        int rightChild = 2 * root + 2;

        if (leftChild < size && salaries[leftChild] > salaries[largest]) {
            largest = leftChild;
        }

        if (rightChild < size && salaries[rightChild] > salaries[largest]) {
            largest = rightChild;
        }

        if (largest != root) {
            double temp = salaries[root];
            salaries[root] = salaries[largest];
            salaries[largest] = temp;

            heapify(salaries, size, largest);
        }
    }

    public static void display(double[] salaries) {
        for (double salary : salaries) {
            System.out.printf("%.2f ", salary);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of applicants: ");
        int n = input.nextInt();

        double[] salaries = new double[n];

        System.out.println("Enter expected salaries:");
        for (int i = 0; i < n; i++) {
            salaries[i] = input.nextDouble();
        }

        heapSort(salaries);

        System.out.println("Salary demands in ascending order:");
        display(salaries);

        input.close();
    }
}
