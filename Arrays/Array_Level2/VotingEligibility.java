import java.util.Scanner;

public class VotingEligibility {

    public static int[] generateRandomAges(int numberOfStudents) {
        int[] ages = new int[numberOfStudents];

        for (int i = 0; i < numberOfStudents; i++) {
            ages[i] = 10 + (int) (Math.random() * 90);
        }

        return ages;
    }

    public static String[][] checkVotingEligibility(int[] ages) {
        String[][] result = new String[ages.length][2];

        for (int i = 0; i < ages.length; i++) {
            result[i][0] = String.valueOf(ages[i]);

            if (ages[i] < 0) {
                result[i][1] = "false";
            } else {
                result[i][1] = String.valueOf(ages[i] >= 18);
            }
        }

        return result;
    }

    public static void display(String[][] data) {
        System.out.printf("%-12s %-15s%n", "Age", "Can Vote");
        System.out.println("----------------------------");

        for (String[] row : data) {
            System.out.printf("%-12s %-15s%n", row[0], row[1]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] ages = new int[10];

        System.out.println("Enter the age of 10 students:");

        for (int i = 0; i < ages.length; i++) {
            System.out.print("Student " + (i + 1) + ": ");
            ages[i] = input.nextInt();
        }

        String[][] result = checkVotingEligibility(ages);
        display(result);

        input.close();
    }
}
