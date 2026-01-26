import java.util.Scanner;

public class BMIMultiDimensional {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();

        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        for (int i = 0; i < number; i++) {
            double height;
            double weight;

            do {
                height = sc.nextDouble();
            } while (height <= 0);

            do {
                weight = sc.nextDouble();
            } while (weight <= 0);

            personData[i][0] = height;
            personData[i][1] = weight;
        }

        for (int i = 0; i < number; i++) {
            double height = personData[i][0];
            double weight = personData[i][1];

            double bmi = weight / (height * height);
            personData[i][2] = bmi;

            if (bmi <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (bmi <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (bmi <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        for (int i = 0; i < number; i++) {
            System.out.println("Height: " + personData[i][0] +
                               ", Weight: " + personData[i][1] +
                               ", BMI: " + personData[i][2] +
                               ", Status: " + weightStatus[i]);
        }

        sc.close();
    }
}
