import java.io.*;
import java.util.*;

public class BMakeAlmostEqualWithMod {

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
            int n = r.nextInt();
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = r.nextLong();
            }
            long ans = 0;
            for (int p = 1; p <= 59; p++) {
                long k = 1L << p; 
                Set<Long> distinct = new HashSet<>();
                for (long x : a) {
                    distinct.add(x % k);
                }
                if (distinct.size() == 2) {
                    ans = k;
                    break;
                }
            }

            pw.println(ans);
        }

        pw.close();
    }
}