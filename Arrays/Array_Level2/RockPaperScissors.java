import java.util.Scanner;

public class RockPaperScissors {

    public static String getComputerChoice() {
        int choice = (int) (Math.random() * 3);

        if (choice == 0) {
            return "rock";
        } else if (choice == 1) {
            return "paper";
        } else {
            return "scissors";
        }
    }

    public static String findWinner(String user, String computer) {
        if (user.equals(computer)) {
            return "Draw";
        }

        if ((user.equals("rock") && computer.equals("scissors"))
                || (user.equals("paper") && computer.equals("rock"))
                || (user.equals("scissors") && computer.equals("paper"))) {
            return "User";
        }

        return "Computer";
    }

    public static String[][] calculateStatistics(
            int userWins, int computerWins, int draws, int totalGames) {

        String[][] stats = new String[3][4];

        stats[0][0] = "User";
        stats[0][1] = String.valueOf(userWins);
        stats[0][2] = String.format("%.2f", userWins / (double) totalGames);
        stats[0][3] = String.format("%.2f%%",
                userWins * 100.0 / totalGames);

        stats[1][0] = "Computer";
        stats[1][1] = String.valueOf(computerWins);
        stats[1][2] = String.format("%.2f",
                computerWins / (double) totalGames);
        stats[1][3] = String.format("%.2f%%",
                computerWins * 100.0 / totalGames);

        stats[2][0] = "Draw";
        stats[2][1] = String.valueOf(draws);
        stats[2][2] = String.format("%.2f",
                draws / (double) totalGames);
        stats[2][3] = String.format("%.2f%%",
                draws * 100.0 / totalGames);

        return stats;
    }

    public static void displayGameResult(
            int game, String user, String computer, String winner) {

        System.out.printf("%-8d %-12s %-12s %-12s%n",
                game, user, computer, winner);
    }

    public static void displayStatistics(String[][] stats) {
        System.out.println("\nStatistics:");
        System.out.printf("%-12s %-10s %-10s %-12s%n",
                "Player", "Wins", "Average", "Percentage");
        System.out.println("---------------------------------------------");

        for (String[] row : stats) {
            System.out.printf("%-12s %-10s %-10s %-12s%n",
                    row[0], row[1], row[2], row[3]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of games: ");
        int games = input.nextInt();

        if (games <= 0) {
            System.out.println("Number of games must be greater than 0.");
            input.close();
            return;
        }

        int userWins = 0;
        int computerWins = 0;
        int draws = 0;

        System.out.printf("%-8s %-12s %-12s %-12s%n",
                "Game", "User", "Computer", "Winner");
        System.out.println("---------------------------------------------");

        for (int i = 1; i <= games; i++) {
            String userChoice;

            while (true) {
                System.out.print("Game " + i
                        + " - enter rock, paper, or scissors: ");
                userChoice = input.next().toLowerCase();

                if (userChoice.equals("rock")
                        || userChoice.equals("paper")
                        || userChoice.equals("scissors")) {
                    break;
                }

                System.out.println("Invalid choice. Try again.");
            }

            String computerChoice = getComputerChoice();
            String winner = findWinner(userChoice, computerChoice);

            if (winner.equals("User")) {
                userWins++;
            } else if (winner.equals("Computer")) {
                computerWins++;
            } else {
                draws++;
            }

            displayGameResult(i, userChoice, computerChoice, winner);
        }

        String[][] stats = calculateStatistics(
                userWins, computerWins, draws, games);

        displayStatistics(stats);

        input.close();
    }
}
