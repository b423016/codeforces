import java.io.*;
import java.util.*;

import static java.lang.System.out;

public class trans {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }

    private static void solve(FastReader sc) {
        int n = sc.nextInt();
        long totalSum = 0;
        long oddIndicesSum = 0;
        long oddIndicesCount = 0;

        for (int i = 0; i < n; i++) {
            long val = sc.nextLong();
            totalSum += val;
            if (i % 2 != 0) {
                oddIndicesSum += val;
                oddIndicesCount++;
            }
        }
        if (totalSum % n != 0) {
            out.println("NO");
            return;
        }

        long target = totalSum / n;
        if (oddIndicesSum == target * oddIndicesCount) {
            out.println("YES");
        } else {
            out.println("NO");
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