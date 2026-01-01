import java.io.*;
import java.util.*;

public class snowflakes {
    static final int maxn = 1_000_000;
    static final Set<Long> set = new HashSet<>();
    static {
        for (long k = 2; k * k < maxn; k++) {
            long kn = k * k;
            long sum = 1 + k + kn;
            while (sum <= maxn) {
                set.add(sum);
                if (kn > maxn / k) {
                    break;
                }
                kn *= k;
                sum += kn;
            }
        }
    }

    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        StringBuilder output = new StringBuilder();
        while (t-- > 0) {
            solve(sc, output);
        }
        System.out.print(output);
    }

    public static void solve(FastReader sc, StringBuilder output) {
        long n = sc.nextLong();
        if (set.contains(n)) {
            output.append("YES\n");
        } else {
            output.append("NO\n");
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