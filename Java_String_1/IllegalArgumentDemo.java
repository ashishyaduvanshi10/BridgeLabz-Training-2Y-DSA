import java.util.Scanner;

public class IllegalArgumentDemo {

    public static void generateException(String s) {
        System.out.println(s.substring(5, 2));
    }

    public static void handleException(String s) {
        try {
            System.out.println(s.substring(5, 2));
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException caught");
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
