import java.io.*;
import java.util.*;

public class permg {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }

    private static void solve(FastReader sc) {
        int n = sc.nextInt();
        long k = sc.nextLong(); // k can be up to 10^9, so use long
        int PB = sc.nextInt();  // Bodya's start position
        int PS = sc.nextInt();  // Sasha's start position

        // Using 1-based indexing to make jumping through the permutation easier
        int[] p = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            p[i] = sc.nextInt();
        }

        long[] a = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            a[i] = sc.nextLong();
        }

        // Calculate maximum possible scores for both players
        long bodyaScore = getMaxScore(PB, n, k, p, a);
        long sashaScore = getMaxScore(PS, n, k, p, a);

        // Determine the winner
        if (bodyaScore > sashaScore) {
            System.out.println("Bodya");
        } else if (sashaScore > bodyaScore) {
            System.out.println("Sasha");
        } else {
            System.out.println("Draw");
        }
    }

    // Helper method to calculate the maximum score a player can get
    private static long getMaxScore(int startPos, int n, long k, int[] p, long[] a) {
        long maxScore = 0;
        long currentPathSum = 0;
        int currentPos = startPos;
        long maxSteps = Math.min(n, k);

        for (long step = 1; step <= maxSteps; step++) {
            long remainingTurns = k - step + 1;
            long campScore = currentPathSum + (a[currentPos] * remainingTurns);

            maxScore = Math.max(maxScore, campScore);
            currentPathSum += a[currentPos];
            currentPos = p[currentPos];
        }

        return maxScore;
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