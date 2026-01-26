import java.util.Scanner;

public class NumberFormatDemo {

    public static void generateException(String s) {
        System.out.println(Integer.parseInt(s));
    }

    public static void handleException(String s) {
        try {
            System.out.println(Integer.parseInt(s));
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException caught");
        } catch (RuntimeException e) {
            System.out.println("RuntimeException caught");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        generateException(input);
        handleException(input);

        sc.close();
    }
}
