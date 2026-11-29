import java.io.*;
import java.util.*;

public class CPrependAndAppend {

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
            int result = n;

            for (int i = 0; i < n / 2; i++) {
                char left = s.charAt(i);
                char right = s.charAt(n - i - 1);
                if ((left == '0' && right == '1' )|| (left == '1' && right == '0')) {
                    result -= 2;
                } else{
                    break;
                }
            }
            pw.println(result);
          
        }

        pw.close();
    }
}