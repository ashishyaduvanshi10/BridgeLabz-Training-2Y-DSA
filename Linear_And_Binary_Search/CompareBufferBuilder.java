public class CompareBufferBuilder {
    public static void main(String[] args) {
        int n = 1_000_000;

        long startBuffer = System.nanoTime();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < n; i++) {
            stringBuffer.append("hello");
        }
        long endBuffer = System.nanoTime();

        long startBuilder = System.nanoTime();
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < n; i++) {
            stringBuilder.append("hello");
        }
        long endBuilder = System.nanoTime();

        long timeBuffer = endBuffer - startBuffer;
        long timeBuilder = endBuilder - startBuilder;

        System.out.println("Time taken by StringBuffer: " + timeBuffer + " ns");
        System.out.println("Time taken by StringBuilder: " + timeBuilder + " ns");
    }
}
