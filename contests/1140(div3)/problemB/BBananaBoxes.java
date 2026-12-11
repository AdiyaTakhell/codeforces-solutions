import java.io.*;
import java.util.*;

public class BBananaBoxes {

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
            int[] pos = new int[n + 1];
            for (int i = 1; i <= n; i++) {
                int ban = r.nextInt();
                pos[ban] = i;
            }
            long ans = 0;
            int current = 1;

            for (int ban = n; ban >= 1; ban--) {
                int x = pos[ban];
                ans += Math.abs(current - x);
                current = x;
            }
            pw.println(ans);
        }

        pw.close();
    }
}