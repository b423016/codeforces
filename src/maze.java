import java.io.*;
import java.util.*;

public class maze {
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

        if (k > 0 && k < n) {
            System.out.println("NO");
            return;
        }

        char[][] grid = new char[n][n];

        // Step 1: initialize all rows as safe cycles
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j + 1 < n) grid[i][j] = 'R';
                else grid[i][j] = 'L';
            }
        }

        int rows = k / n;
        int rem = k % n;

        // Step 2: full escape rows at the BOTTOM
        for (int i = n - rows; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = 'D';
            }
        }

        // Step 3: partial escape row (just above full rows)
        if (rem > 0) {
            int r = n - rows - 1;
            for (int j = 0; j < rem; j++) {
                grid[r][j] = 'D';
            }
        }

        System.out.println("YES");
        for (int i = 0; i < n; i++) {
            System.out.println(new String(grid[i]));
        }
    }

    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        String next() {
            while (st == null || !st.hasMoreTokens()) {
                try {
                    st = new StringTokenizer(br.readLine());
                } catch (IOException e) {
                    return null;
                }
            }
            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }
    }
}
