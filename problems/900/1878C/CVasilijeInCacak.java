import java.io.*;
import java.util.*;

public class CVasilijeInCacak {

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

            long n = r.nextLong();
            long k = r.nextLong();
            long x = r.nextLong();

            long minimumSum = (long) k * (k + 1) / 2;

            long maximumSum = (long) n * (n + 1) / 2
                    - (long) (n - k) * (n - k + 1) / 2;

            if (minimumSum <= x && x <= maximumSum) {
                pw.println("YES");
            } else {
                pw.println("NO");
            }
        }

        pw.close();
    }
}