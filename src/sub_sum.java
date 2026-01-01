import java.io.*;
import java.util.*;

public class sub_sum {
    static final long MOD = 1000000007L;

    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }

    private static void solve(FastReader sc) {
        int n = sc.nextInt();
        long k = sc.nextLong();
        long currentKadane = 0;
        long maxSub = 0;
        long totalSum = 0;

        for (int i = 0; i < n; i++) {
            long x = sc.nextLong();
            totalSum += x;

            currentKadane += x;
            if (currentKadane < 0) {
                currentKadane = 0;
            }
            maxSub = Math.max(maxSub, currentKadane);
        }
        long powerOf2 = modPow(2, k, MOD);
        long geometricMultiplier = (powerOf2 - 1 + MOD) % MOD;

        long addedAmount = (maxSub % MOD) * geometricMultiplier % MOD;
        long ans = (totalSum % MOD + addedAmount) % MOD;
        System.out.println((ans + MOD) % MOD);
    }

    static long modPow(long base, long exp, long mod) {
        long res = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1) == 1) res = res * base % mod;
            base = base * base % mod;
            exp >>= 1;
        }
        return res;
    }

    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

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

        int nextInt() { return Integer.parseInt(next()); }
        long nextLong() { return Long.parseLong(next()); }
    }
}