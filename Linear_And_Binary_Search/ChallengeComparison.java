import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ChallengeComparison {
    public static void main(String[] args) {
        int n = 1_000_000;

        long startBuilder = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append("hello");
        }
        long endBuilder = System.nanoTime();

        long startBuffer = System.nanoTime();
        StringBuffer sbf = new StringBuffer();
        for (int i = 0; i < n; i++) {
            sbf.append("hello");
        }
        long endBuffer = System.nanoTime();

        System.out.println("StringBuilder time: " + (endBuilder - startBuilder) + " ns");
        System.out.println("StringBuffer time: " + (endBuffer - startBuffer) + " ns");

        // FileReader word count
        String filePath = "largefile.txt"; // file should be ~100MB
        int wordCount = 0;

        long startFileReader = System.nanoTime();
        try {
            FileReader fr = new FileReader(filePath);
            BufferedReader br = new BufferedReader(fr);
            String line;
            while ((line = br.readLine()) != null) {
                String[] words = line.split("\\s+");
                wordCount += words.length;
            }
            br.close();
            fr.close();
        } catch (IOException e) {
            System.out.println("FileReader error: " + e.getMessage());
        }
        long endFileReader = System.nanoTime();

        System.out.println("FileReader word count: " + wordCount);
        System.out.println("FileReader time: " + (endFileReader - startFileReader) + " ns");

        // InputStreamReader word count
        wordCount = 0;

        long startInputStream = System.nanoTime();
        try {
            FileInputStream fis = new FileInputStream(filePath);
            InputStreamReader isr = new InputStreamReader(fis, "UTF-8");
            BufferedReader br = new BufferedReader(isr);

            String line;
            while ((line = br.readLine()) != null) {
                String[] words = line.split("\\s+");
                wordCount += words.length;
            }

            br.close();
            isr.close();
            fis.close();
        } catch (IOException e) {
            System.out.println("InputStreamReader error: " + e.getMessage());
        }
        long endInputStream = System.nanoTime();

        System.out.println("InputStreamReader word count: " + wordCount);
        System.out.println("InputStreamReader time: " + (endInputStream - startInputStream) + " ns");
    }
}
