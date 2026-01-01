import java.util.*;

public class preparing {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            for (int i = 0; i < n; i++) {
                b[i] = sc.nextInt();
            }

            System.out.println(maxDifference(a, b, n));
        }
        sc.close();
    }

    public static int maxDifference(int[] a, int[] b, int n) {
        int[] dp = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int practiceToday = a[i] - (i + 1 < n ? b[i + 1] : 0);
            dp[i + 1] = Math.max(dp[i + 1], dp[i] + practiceToday);
            dp[i + 1] = Math.max(dp[i + 1], dp[i]);
        }
        return dp[n];
    }
}