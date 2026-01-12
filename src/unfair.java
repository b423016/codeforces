import java.util.Scanner;

public class unfair {
    static long[][] C = new long[65][65];

    static {
        for (int i = 0; i <= 60; i++) {
            C[i][0] = 1;
            for (int j = 1; j <= i; j++) {
                C[i][j] = C[i - 1][j - 1] + C[i - 1][j];
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int t = sc.nextInt();
            while (t-- > 0) {
                long n = sc.nextLong();
                long k = sc.nextLong();
                solve(n, k);
            }
        }
    }

    private static void solve(long n, long k) {
        int d = Long.numberOfTrailingZeros(n);

        long ans = 0;
        if (d + 1 > k)
            ans++;

        for (int L = 1; L <= d; L++) {

            int maxJ = L - 1;
            long minJ = k - L + 1;
            if (minJ <= maxJ) {
                int startJ = (int) Math.max(0, minJ);
                for (int j = startJ; j <= maxJ; j++) {
                    ans += C[maxJ][j];
                }
            }
        }

        System.out.println(ans);
    }
}