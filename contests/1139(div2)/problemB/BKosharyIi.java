import java.io.*;
import java.util.*;

public class BKosharyIi {

    static class InputReader {
        BufferedReader reader;
        StringTokenizer tokenizer;

        public InputReader(InputStream stream) {
            reader = new BufferedReader(new InputStreamReader(stream), 32768);
            tokenizer = null;
        }

        String next() {
            while (tokenizer == null || !tokenizer.hasMoreTokens()) {
                try {
                    tokenizer = new StringTokenizer(reader.readLine());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            return tokenizer.nextToken();
        }

        public int nextInt() {
            return Integer.parseInt(next());
        }

        public long nextLong() {
            return Long.parseLong(next());
        }

        public double nextDouble() {
            return Double.parseDouble(next());
        }
    }

    static InputReader r = new InputReader(System.in);
    static PrintWriter pw = new PrintWriter(System.out);

    public static void main(String[] args) {
        int t = r.nextInt();
        while (t-- > 0) {
            long x = r.nextLong();
            long k = r.nextLong();
            long rem = k % 2;
            long minSum = (3L * k - rem) / 2;
            long maxSum = (5L * k + rem) / 2;
            if (x >= minSum && x <= maxSum) {
                pw.println("Yes");
            } else {
                pw.println("No");
            }

        }

        pw.close();
    }
}