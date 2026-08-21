import java.util.Scanner;

public class BMIReport {
    public static String[] calculateBMI(double weight, double heightCm) {
        double heightM = heightCm / 100.0;
        double bmi = weight / (heightM * heightM);
        String status;

        if (bmi <= 18.4) {
            status = "Underweight";
        } else if (bmi <= 24.9) {
            status = "Normal";
        } else if (bmi <= 39.9) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        return new String[] {
            String.format("%.2f", bmi),
            status
        };
    }

    public static String[][] createReport(double[][] data) {
        String[][] report = new String[data.length][4];

        for (int i = 0; i < data.length; i++) {
            double weight = data[i][0];
            double height = data[i][1];
            String[] bmiData = calculateBMI(weight, height);

            report[i][0] = String.format("%.2f", height);
            report[i][1] = String.format("%.2f", weight);
            report[i][2] = bmiData[0];
            report[i][3] = bmiData[1];
        }

        return report;
    }

    public static void display(String[][] report) {
        System.out.printf("%-8s %-12s %-12s %-10s %-15s%n",
                "Person", "Height(cm)", "Weight(kg)", "BMI", "Status");
        System.out.println("------------------------------------------------------------");

        for (int i = 0; i < report.length; i++) {
            System.out.printf("%-8d %-12s %-12s %-10s %-15s%n",
                    i + 1, report[i][0], report[i][1],
                    report[i][2], report[i][3]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[][] data = new double[10][2];

        for (int i = 0; i < 10; i++) {
            System.out.println("Person " + (i + 1));

            System.out.print("Enter weight in kg: ");
            data[i][0] = input.nextDouble();

            System.out.print("Enter height in cm: ");
            data[i][1] = input.nextDouble();
        }

        String[][] report = createReport(data);
        System.out.println();
        display(report);

        input.close();
    }
}
