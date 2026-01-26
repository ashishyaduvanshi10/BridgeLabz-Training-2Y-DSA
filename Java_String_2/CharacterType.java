import java.util.Scanner;

public class CharacterType {

    public static String checkChar(char c) {
        if (c >= 'A' && c <= 'Z') {
            c = (char) (c + 32);
        }

        if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
            return "Vowel";
        } else if (c >= 'a' && c <= 'z') {
            return "Consonant";
        } else {
            return "Not a Letter";
        }
    }

    public static String[][] findCharTypes(String s) {
        String[][] result = new String[s.length()][2];

        for (int i = 0; i < s.length(); i++) {
            result[i][0] = String.valueOf(s.charAt(i));
            result[i][1] = checkChar(s.charAt(i));
        }

        return result;
    }

    public static void displayTable(String[][] data) {
        System.out.println("Character\tType");
        for (int i = 0; i < data.length; i++) {
            System.out.println(data[i][0] + "\t\t" + data[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();

        String[][] data = findCharTypes(text);
        displayTable(data);

        sc.close();
    }
}
