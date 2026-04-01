import java.io.*;
import java.util.*;

import static java.lang.Math.max;

public class dp1 {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }

    private static void solve(FastReader sc) {
        int n = 10;
        int[] a = new int[n];
        for(int i = 0; i< n; i++){
            a[i] = sc.nextInt();
        }
        int[][] dp = new int[n][2];
        dp[0][0] = a[0];
        dp[1][0] = max(a[0],a[1]);
        for(int i = 2; i<n ; i++){
            dp[i][0] = Math.max(dp[i-1][0], a[i]+dp[i-2][0]);
        }
        dp[0][1] = a[0];
        dp[1][1] = Math.max(dp[1][0], a[0] + a[1]);
        dp[2][1] = max(a[3], max(dp[1][1],dp[0][1]));
        for(int i = 3; i<n ; i++){
            dp[i][1] = max(dp[i-1][1], max(a[i]+dp[i-2][1],a[i] + a[i-1]+ dp[i-3][0]));
        }
        System.out.println(max(dp[n-1][1],dp[n-1][0]));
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