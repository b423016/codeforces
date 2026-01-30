import java.io.*;
import java.util.*;

public class div3c {
    public static void main(String[] args) {
        FastReader sc = new FastReader(System.in);
        PrintWriter out = new PrintWriter(System.out);

        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc, out);
        }
        out.flush();
    }

    private static void solve(FastReader sc, PrintWriter out) {
        int n = sc.nextInt();
        int[] a = new int[n];
        int mini = Integer.MAX_VALUE;
        int maxi = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            if (a[i] < mini) mini = a[i];
            if (a[i] > maxi) maxi = a[i];
        }
        int[] b = a.clone();
        Arrays.sort(b);
        boolean s = true;
        for (int i = 0; i < n; i++) {
            if (a[i] != b[i]) {
                s = false;
                break;
            }
        }

        if (s) {
            out.println("-1");
            return;
        }

        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            if (a[i] != b[i]) {
                int kn = Math.max(a[i] - mini, maxi - a[i]);
                ans = Math.min(ans, kn);
            }
        }

        out.println(ans);
    }
    static class FastReader {
        BufferedReader br;
        StringTokenizer st;

        public FastReader(InputStream in) {
            br = new BufferedReader(new InputStreamReader(in));
        }

        String next() {
            while (st == null || !st.hasMoreTokens()) {
                try {
                    String line = br.readLine();
                    if (line == null) return null;
                    st = new StringTokenizer(line);
                } catch (IOException e) {
                    e.printStackTrace();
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