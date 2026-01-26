import java.util.Scanner;

public class ShortestLongestWord {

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

        String[] words = new String[spaceCount + 1];
        int wordIndex = 0;
        String word = "";

        for (int i = 0; i < length; i++) {
            if (s.charAt(i) != ' ') {
                word += s.charAt(i);
            } else {
                words[wordIndex] = word;
                wordIndex++;
                word = "";
            }
        }
        words[wordIndex] = word;

        return words;
    }

    public static String[][] wordsWithLength(String[] words) {
        String[][] result = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }
        return result;
    }

    public static int[] findShortestLongest(String[][] data) {
        int shortest = Integer.parseInt(data[0][1]);
        int longest = Integer.parseInt(data[0][1]);
        int shortestIndex = 0;
        int longestIndex = 0;

        for (int i = 1; i < data.length; i++) {
            int len = Integer.parseInt(data[i][1]);

            if (len < shortest) {
                shortest = len;
                shortestIndex = i;
            }

            if (len > longest) {
                longest = len;
                longestIndex = i;
            }
        }

        return new int[]{shortestIndex, longestIndex};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();

        String[] words = customSplit(text);
        String[][] data = wordsWithLength(words);

        int[] result = findShortestLongest(data);

        System.out.println("Shortest Word: " + data[result[0]][0]);
        System.out.println("Longest Word: " + data[result[1]][0]);

        sc.close();
    }
}
