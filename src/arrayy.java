import java.io.*;
import java.util.*;

public class arrayy {
    public static void main(String[] args) {
        FastScanner sc = new FastScanner();
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            for (int i = 0; i < n; i++) {
                int cntg = 0;
                int cnts = 0;
                for (int j = i + 1; j < n; j++) {
                    if (a[j] > a[i]) {
                        cntg++;
                    } else if (a[j] < a[i]) {
                        cnts++;
                    }
                }
                sb.append(Math.max(cntg, cnts)).append(" ");
            }
            sb.append("\n");
        }
        System.out.print(sb.toString());
    }
    static class FastScanner {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");

        String next() {
            while (!st.hasMoreTokens()) {
                try {
                    String line = br.readLine();
                    if (line == null) return null;
                    st = new StringTokenizer(line);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }
    }
}