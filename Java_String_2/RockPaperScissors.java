import java.util.Scanner;

public class RockPaperScissors {

    public static String getComputerChoice() {
        int choice = (int) (Math.random() * 3);
        if (choice == 0) return "rock";
        if (choice == 1) return "paper";
        return "scissors";
    }

    public static String findWinner(String user, String computer) {
        if (user.equals(computer)) {
            return "Draw";
        } else if (user.equals("rock") && computer.equals("scissors")) {
            return "User";
        } else if (user.equals("paper") && computer.equals("rock")) {
            return "User";
        } else if (user.equals("scissors") && computer.equals("paper")) {
            return "User";
        } else {
            return "Computer";
        }
    }

    public static String[][] calculateStats(int userWins, int computerWins, int games) {
        String[][] stats = new String[3][2];

        stats[0][0] = "User Wins";
        stats[0][1] = String.valueOf(userWins);

        stats[1][0] = "Computer Wins";
        stats[1][1] = String.valueOf(computerWins);

        double userPercent = (double) userWins / games * 100;
        double compPercent = (double) computerWins / games * 100;

        stats[2][0] = "Winning %";
        stats[2][1] = "User: " + String.format("%.2f", userPercent) +
                       " Computer: " + String.format("%.2f", compPercent);

        return stats;
    }

    public static void displayResults(String[][] games, String[][] stats) {
        System.out.println("Game\tUser\tComputer\tWinner");
        for (int i = 0; i < games.length; i++) {
            System.out.println((i + 1) + "\t" + games[i][0] + "\t" + games[i][1] + "\t\t" + games[i][2]);
        }

        System.out.println("\nStats:");
        for (int i = 0; i < stats.length; i++) {
            System.out.println(stats[i][0] + " : " + stats[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        n = sc.nextInt();

        String[][] games = new String[n][3];
        int userWins = 0;
        int computerWins = 0;

        for (int i = 0; i < n; i++) {
            String userChoice = sc.next();
            String compChoice = getComputerChoice();

            String winner = findWinner(userChoice, compChoice);

            if (winner.equals("User")) {
                userWins++;
            } else if (winner.equals("Computer")) {
                computerWins++;
            }

            games[i][0] = userChoice;
            games[i][1] = compChoice;
            games[i][2] = winner;
        }

        String[][] stats = calculateStats(userWins, computerWins, n);
        displayResults(games, stats);

        sc.close();
    }
}
