import java.util.Scanner;

public class SplitTextCompare {

    public static int findLength(String s) {
        int count = 0;
        while (true) {
            try {
                s.charAt(count);
                count++;
            } catch (StringIndexOutOfBoundsException e) {
                break;
            }
        }
        return count;
    }

    public static String[] customSplit(String s) {
        int length = findLength(s);
        int spaceCount = 0;

        for (int i = 0; i < length; i++) {
            if (s.charAt(i) == ' ') {
                spaceCount++;
            }
        }

        int[] spaceIndexes = new int[spaceCount];
        int idx = 0;

        for (int i = 0; i < length; i++) {
            if (s.charAt(i) == ' ') {
                spaceIndexes[idx] = i;
                idx++;
            }
        }

        String[] words = new String[spaceCount + 1];
        int start = 0;

        for (int i = 0; i < spaceCount; i++) {
            int end = spaceIndexes[i];
            String word = "";
            for (int j = start; j < end; j++) {
                word += s.charAt(j);
            }
            words[i] = word;
            start = end + 1;
        }

        String lastWord = "";
        for (int j = start; j < length; j++) {
            lastWord += s.charAt(j);
        }
        words[spaceCount] = lastWord;

        return words;
    }

    public static boolean compareArrays(String[] a, String[] b) {
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (!a[i].equals(b[i])) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();

        String[] customWords = customSplit(text);
        String[] splitWords = text.split(" ");

        boolean result = compareArrays(customWords, splitWords);

        System.out.println(result);

        sc.close();
    }
}
