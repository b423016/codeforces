import java.io.*;
import java.util.*;

public class test {

    public static long calc(int N, int M, List<Integer> A, List<Integer> B) {
        long[][] dp = new long[N + 1][M + 1];
        for (int i = 0; i <= N; i++) {
            Arrays.fill(dp[i], Long.MAX_VALUE);
        }
        dp[0][0] = 0;

        for (int i = 0; i <= N; i++) {
            for (int j = 0; j <= M; j++) {
                if (dp[i][j] == Long.MAX_VALUE) continue;

                if (i < N) {
                    int k_left = j;
                    int k_right = M - j;
                    long discord = (long) A.get(i) * Math.abs(k_left - k_right);
                    dp[i + 1][j] = Math.min(dp[i + 1][j], dp[i][j] + discord);
                }

                if (j < M) {
                    int g_left = i;
                    int g_right = N - i;
                    long discord = (long) B.get(j) * Math.abs(g_left - g_right);
                    dp[i][j + 1] = Math.min(dp[i][j + 1], dp[i][j] + discord);
                }
            }
        }

        return dp[N][M];
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int N = Integer.parseInt(scan.nextLine().trim());
        int M = Integer.parseInt(scan.nextLine().trim());

        List<Integer> A = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            A.add(Integer.parseInt(scan.nextLine().trim()));
        }

        List<Integer> B = new ArrayList<>();
        for (int i = 0; i < M; i++) {
            B.add(Integer.parseInt(scan.nextLine().trim()));
        }

        System.out.println(calc(N, M, A, B));

        scan.close();
    }
}