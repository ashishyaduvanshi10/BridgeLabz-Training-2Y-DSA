import java.util.Scanner;

public class UppercaseCompare {

    public static String customToUpper(String s) {
        String result = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'a' && c <= 'z') {
                c = (char)(c - 32);
            }
            result += c;
        }
        return result;
    }

    public static boolean compareStrings(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();

        String customUpper = customToUpper(text);
        String builtInUpper = text.toUpperCase();

        boolean isSame = compareStrings(customUpper, builtInUpper);

        System.out.println(customUpper);
        System.out.println(builtInUpper);
        System.out.println(isSame);

        sc.close();
    }
}
