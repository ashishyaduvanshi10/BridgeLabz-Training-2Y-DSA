public class reverseString {
    public static void main(String[] args) {
        String input = "hello";
        StringBuilder sb = new StringBuilder();
        sb.append(input);
        sb.reverse();
        String output = sb.toString();
        System.out.println(output);
    }
}
