import java.io.*;
import java.util.*;

public class AWalkingMaster {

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
            int a = r.nextInt();
            int b = r.nextInt();
            int c = r.nextInt();
            int d = r.nextInt();
            if (d < b) {
                pw.println(-1);
                continue;
            }

            int move = d - b;
            int q = a + move;
            if (q < c) {
                pw.println(-1);
            } else {
                int p = q - c;
                pw.println(p + move);

            }

        }

        pw.close();
    }
}