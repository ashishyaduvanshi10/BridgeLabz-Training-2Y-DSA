import java.util.Scanner;

public class CustomTrim {

    public static int[] findStartEnd(String s) {
        int start = 0;
        int end = s.length() - 1;

        while (start <= end && s.charAt(start) == ' ') {
            start++;
        }

        while (end >= start && s.charAt(end) == ' ') {
            end--;
        }

        return new int[]{start, end};
    }

    public static String customSubstring(String s, int start, int end) {
        String result = "";
        for (int i = start; i <= end; i++) {
            result += s.charAt(i);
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

        int[] points = findStartEnd(text);
        String customTrimmed = customSubstring(text, points[0], points[1]);
        String builtInTrimmed = text.trim();

        boolean result = compareStrings(customTrimmed, builtInTrimmed);

        System.out.println(customTrimmed);
        System.out.println(builtInTrimmed);
        System.out.println(result);

        sc.close();
    }
}
