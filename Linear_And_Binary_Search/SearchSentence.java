public class SearchSentence {
    public static String findSentence(String[] sentences, String word) {
        for (String sentence : sentences) {
            if (sentence.contains(word)) {
                return sentence;
            }
        }
        return "Not Found";
    }

    public static void main(String[] args) {
        String[] sentences = {
            "Java is a programming language",
            "Python is popular",
            "C++ is powerful",
            "Java is used in many applications"
        };

        String word = "Python";
        String result = findSentence(sentences, word);
        System.out.println(result);
    }
}
