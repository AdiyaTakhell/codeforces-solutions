import java.io.*;
import java.util.*;

public class DThreeActivities {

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
            long[] b = new long[n];
            long[] c = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = r.nextLong();
            }
            for (int i = 0; i < n; i++) {
                b[i] = r.nextLong();
            }
            for (int i = 0; i < n; i++) {
                c[i] = r.nextLong();
            }
            int[] A = getTop(a, n);
            int[] B = getTop(b, n);
            int[] C = getTop(c, n);

            long ans = 0;
            for (int x : A) {
                for (int y : B) {
                    for (int z : C) {
                        if (x != y && y != z && z != x) {
                            ans = Math.max(ans, a[x] + b[y] + c[z]);
                        }
                    }
                }
            }
            pw.println(ans);
        }

        pw.close();
    }

    static int[] getTop(long[] arr, int n) {
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) {
            idx[i] = i;
        }
        Arrays.sort(idx, (i, j) -> Long.compare(arr[j], arr[i]));
        return new int[] { idx[0], idx[1], idx[2] };
    }

}