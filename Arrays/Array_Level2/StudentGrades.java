import java.util.Scanner;

public class StudentGrades {

    public static int[][] generateRandomScores(int numberOfStudents) {
        int[][] scores = new int[numberOfStudents][3];

        for (int i = 0; i < numberOfStudents; i++) {
            for (int j = 0; j < 3; j++) {
                scores[i][j] = 10 + (int) (Math.random() * 90);
            }
        }

        return scores;
    }

    public static double[][] calculateResults(int[][] scores) {
        double[][] result = new double[scores.length][3];

        for (int i = 0; i < scores.length; i++) {
            int total = scores[i][0] + scores[i][1] + scores[i][2];
            double average = total / 3.0;
            double percentage = total / 300.0 * 100;

            result[i][0] = total;
            result[i][1] = Math.round(average * 100.0) / 100.0;
            result[i][2] = Math.round(percentage * 100.0) / 100.0;
        }

        return result;
    }

    public static String[][] calculateGrades(double[][] results) {
        String[][] grades = new String[results.length][1];

        for (int i = 0; i < results.length; i++) {
            double percentage = results[i][2];

            if (percentage >= 80) {
                grades[i][0] = "A";
            } else if (percentage >= 70) {
                grades[i][0] = "B";
            } else if (percentage >= 60) {
                grades[i][0] = "C";
            } else if (percentage >= 50) {
                grades[i][0] = "D";
            } else if (percentage >= 40) {
                grades[i][0] = "E";
            } else {
                grades[i][0] = "R";
            }
        }

        return grades;
    }

    public static void displayScorecard(
            int[][] scores, double[][] results, String[][] grades) {

        System.out.printf(
                "%-8s %-9s %-10s %-8s %-8s %-10s %-12s %-7s%n",
                "Student", "Physics", "Chemistry", "Maths",
                "Total", "Average", "Percentage", "Grade");

        System.out.println(
                "--------------------------------------------------------------------------------");

        for (int i = 0; i < scores.length; i++) {
            System.out.printf(
                    "%-8d %-9d %-10d %-8d %-8.0f %-10.2f %-12.2f %-7s%n",
                    i + 1,
                    scores[i][0],
                    scores[i][1],
                    scores[i][2],
                    results[i][0],
                    results[i][1],
                    results[i][2],
                    grades[i][0]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        if (numberOfStudents <= 0) {
            System.out.println("Number of students must be greater than 0.");
            input.close();
            return;
        }

        int[][] scores = new int[numberOfStudents][3];

        for (int i = 0; i < numberOfStudents; i++) {
            System.out.println("\nStudent " + (i + 1));

            System.out.print("Physics marks: ");
            scores[i][0] = input.nextInt();

            System.out.print("Chemistry marks: ");
            scores[i][1] = input.nextInt();

            System.out.print("Maths marks: ");
            scores[i][2] = input.nextInt();
        }

        double[][] results = calculateResults(scores);
        String[][] grades = calculateGrades(results);

        System.out.println();
        displayScorecard(scores, results, grades);

        input.close();
    }
}
