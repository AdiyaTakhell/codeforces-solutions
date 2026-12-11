import java.io.*;
import java.util.*;

public class DBigJumps {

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
            String s = r.next();

            long answer = 0;
            int run = 1;

            for (int i = 1; i < n; i++) {
                char prev = s.charAt(i - 1);
                char cur = s.charAt(i);

                boolean prevHorizontal = (prev == 'L' || prev == 'R');
                boolean curHorizontal = (cur == 'L' || cur == 'R');

                boolean opposite = (prev == 'L' && cur == 'R') ||
                        (prev == 'R' && cur == 'L') ||
                        (prev == 'U' && cur == 'D') ||
                        (prev == 'D' && cur == 'U');

                if (opposite) {
                    answer += run;
                }

                if (prevHorizontal == curHorizontal) {
                    run++;
                } else {
                    run = 1;
                }
            }

            pw.println(answer);
        }

        pw.close();
    }
}