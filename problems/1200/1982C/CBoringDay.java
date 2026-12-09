import java.io.*;
import java.util.*;

public class CBoringDay {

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

        public int nextInt() { return Integer.parseInt(next()); }
        public long nextLong() { return Long.parseLong(next()); }
        public double nextDouble() { return Double.parseDouble(next()); }
    }

    static InputReader r = new InputReader(System.in);
    static PrintWriter pw = new PrintWriter(System.out);

    public static void main(String[] args) {
        int t = r.nextInt();

        while (t-- > 0) {
            int n = r.nextInt();
            long L = r.nextLong();
            long R = r.nextLong();

            int[] card = new int[n];
            for (int i = 0; i < n; i++) card[i] = r.nextInt();

            int rounds = 0;
            long sum = 0;
            int left = 0;

            for (int right = 0; right < n; right++) {
                sum += card[right];

               
                while (left <= right && sum > R) {
                    sum -= card[left];
                    left++;
                }

               
                if (sum >= L) {
                    rounds++;
                    sum = 0;
                    left = right + 1;
                }
            }

            pw.println(rounds);
        }

        pw.close();
    }
}