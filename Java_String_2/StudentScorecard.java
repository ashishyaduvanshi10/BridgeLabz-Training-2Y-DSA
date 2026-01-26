import java.util.Scanner;

public class StudentScorecard {

    public static int[][] generateScores(int n) {
        int[][] scores = new int[n][3];
        for (int i = 0; i < n; i++) {
            scores[i][0] = (int) (Math.random() * 61) + 40;
            scores[i][1] = (int) (Math.random() * 61) + 40;
            scores[i][2] = (int) (Math.random() * 61) + 40;
        }
        return scores;
    }

    public static double[][] calculateTotalAvgPercent(int[][] scores) {
        int n = scores.length;
        double[][] result = new double[n][3];

        for (int i = 0; i < n; i++) {
            int total = scores[i][0] + scores[i][1] + scores[i][2];
            double avg = (double) total / 3.0;
            double percent = (double) total / 300.0 * 100;

            result[i][0] = Math.round(total * 100.0) / 100.0;
            result[i][1] = Math.round(avg * 100.0) / 100.0;
            result[i][2] = Math.round(percent * 100.0) / 100.0;
        }
        return result;
    }

    public static String[] calculateGrade(double[][] data) {
        String[] grades = new String[data.length];

        for (int i = 0; i < data.length; i++) {
            double percent = data[i][2];

            if (percent >= 80) grades[i] = "A";
            else if (percent >= 70) grades[i] = "B";
            else if (percent >= 60) grades[i] = "C";
            else if (percent >= 50) grades[i] = "D";
            else if (percent >= 40) grades[i] = "E";
            else grades[i] = "R";
        }
        return grades;
    }

    public static void displayScorecard(int[][] scores, double[][] data, String[] grades) {
        System.out.println("---------------------------------------------------------------------");
        System.out.println("S.No\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercent\tGrade");
        System.out.println("---------------------------------------------------------------------");

        for (int i = 0; i < scores.length; i++) {
            System.out.println((i + 1) + "\t" + scores[i][0] + "\t" + scores[i][1] + "\t\t" + scores[i][2] + "\t" +
                    (int) data[i][0] + "\t" + data[i][1] + "\t" + data[i][2] + "\t" + grades[i]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[][] scores = generateScores(n);
        double[][] data = calculateTotalAvgPercent(scores);
        String[] grades = calculateGrade(data);

        displayScorecard(scores, data, grades);
        sc.close();
    }
}
