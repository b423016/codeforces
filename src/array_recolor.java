import java.io.*;
import java.util.*;

public class array_recolor {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }

    private static void solve(FastReader sc) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        long[] a = new long[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextLong();
        }
        if (k == 1) {
            long maxRest1 = 0;
            for (int i = 1; i < n; i++) maxRest1 = Math.max(maxRest1, a[i]);
            long option1 = a[0] + maxRest1;

            // Option 2: Last element is a[n-1]
            long maxRest2 = 0;
            for (int i = 0; i < n - 1; i++) maxRest2 = Math.max(maxRest2, a[i]);
            long option2 = a[n - 1] + maxRest2;

            System.out.println(Math.max(option1, option2));
        }
        else {
            Arrays.sort(a);
            long sum = 0;
            for (int i = 0; i <= k; i++) {
                sum += a[n - 1 - i];
            }
            System.out.println(sum);
        }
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