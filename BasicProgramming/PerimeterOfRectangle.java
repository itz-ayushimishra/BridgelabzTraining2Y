package BasicProgramming;

import java.util.Scanner;

public class PerimeterOfRectangle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the length of the rectangle: ");
        double length = scanner.nextDouble();
        System.out.print("Enter the breadth of the rectangle: ");
        double breadth = scanner.nextDouble();

        double perimeter = 2 * (length + breadth);
        System.out.println("Perimeter of the rectangle is: " + perimeter);

        scanner.close();
    }
}
