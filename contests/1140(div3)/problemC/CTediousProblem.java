import java.io.*;
import java.util.*;

public class CTediousProblem {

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
        while (t-->0) {
            int n = r.nextInt();
            long x = r.nextLong();
            long[] a = new long[n];
            for(int i = 0 ; i < n ; i++) {
                a[i] = r.nextLong();
            }
            long prev = 0;
            StringBuilder ans = new StringBuilder();
            boolean possible = true;
            for(int i = 0 ; i < n ; i++) {
                boolean found = false;
                long bestValue = Long.MAX_VALUE;
                char best ='?';
                if (a[i] >= prev) {
                    if(a[i] < bestValue) {
                        bestValue = a[i];
                        best = '-';
                        found = true;
                    }                    
                }
                long plus = a[i] + x;
                if(plus >= prev) {
                    if(plus < bestValue) {
                        bestValue = plus;
                        best = '+';
                        found = true;
                    }
                }
                long mul = a[i] * x;
                if(mul >= prev) {
                    if(mul < bestValue) {{
                        bestValue = mul;
                        best = '*';
                        found = true;
                    }}
                }
                if(!found) {
                    possible = false;
                    break;
                }
                prev = bestValue;
                ans.append(best);
            }
            if(possible) {
                pw.println(ans.toString());
            } else{
                pw.println(-1);
            }
            
        }

        pw.close();
    }
}