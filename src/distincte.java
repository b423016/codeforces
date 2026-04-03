import java.io.*;
import java.util.*;

public class distincte {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }

    private static void solve(FastReader sc) {
        int n = sc.nextInt();
        long[] b = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            b[i] = sc.nextLong();
        }
        int[] a = new int[n + 1];
        int next = 1;
        for (int i = 1; i <= n; i++) {
            long diff = b[i] - b[i - 1];

            if (diff == i) {
                a[i] = next;
                next++;
            } else {
                a[i] = a[i - (int)diff];
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            sb.append(a[i]).append(" ");
        }
        System.out.println(sb.toString().trim());
    }

    static class FastReader {
        BufferedReader br;
        StringTokenizer st;

        public FastReader() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (st == null || !st.hasMoreElements()) {
                try {
                    st = new StringTokenizer(br.readLine());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }

        long nextLong() {
            return Long.parseLong(next());
        }

        double nextDouble() {
            return Double.parseDouble(next());
        }

        String nextLine() {
            String str = "";
            try {
                str = br.readLine();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return str;
        }
    }
}