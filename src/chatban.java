import java.io.*;
import java.util.*;

public class chatban {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }

    static long get(int k){
        return (long) k *(k+1) >> 1;
    }

    private static void solve(FastReader sc) {
        int k = sc.nextInt();
        long x = sc.nextLong();

        long l = 1, r = 2L * k - 1;
        long res = 2L * k - 1;
        boolean over;

        while (l <= r) {
            long mid = (l + r) >> 1;

            if (mid >= k) {
                over = (get(k) + get(k - 1) - get((int)(2L * k - 1 - mid)) >= x);
            } else {
                over = (get((int) mid) >= x);
            }

            if (over) {
                res = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        System.out.println(res);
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