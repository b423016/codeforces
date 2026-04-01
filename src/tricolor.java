import java.io.*;
import java.util.*;

public class tricolor {
    static PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
        out.flush();
    }

    public static void solve(FastReader sc) {
        int[] cnt = new int[3];
        cnt[0] = sc.nextInt();
        cnt[1] = sc.nextInt();
        cnt[2] = sc.nextInt();
        char[] ch = {'R', 'G', 'B'};
        int max_i = 0;
        if (cnt[1] > cnt[max_i]) max_i = 1;
        if (cnt[2] > cnt[max_i]) max_i = 2;

        int sumOther = cnt[0] + cnt[1] + cnt[2] - cnt[max_i];
        if (cnt[max_i] > sumOther + 1) {
            cnt[max_i] = sumOther + 1;
        }

        int n = cnt[0] + cnt[1] + cnt[2];
        StringBuilder sb = new StringBuilder(n);

        for (int i = 0; i < n; i++) {
            int best_c = -1;
            int max_c = -1;

            for (int c = 0; c < 3; c++) {
                if (cnt[c] == 0) continue;

                if (i >= 1 && sb.charAt(i - 1) == ch[c]) continue;
                if (i >= 3 && sb.charAt(i - 3) == ch[c]) continue;

                if (cnt[c] > max_c) {
                    max_c = cnt[c];
                    best_c = c;
                } else if (cnt[c] == max_c) {
                    if (i >= 2 && sb.charAt(i - 2) == ch[c]) {
                        best_c = c;
                    }
                }
            }

            sb.append(ch[best_c]);
            cnt[best_c]--;
        }

        out.println(sb.toString());
    }

    static class FastReader {
        BufferedReader br;
        StringTokenizer st;

        public FastReader() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (st == null || !st.hasMoreElements()) {
                try { st = new StringTokenizer(br.readLine()); }
                catch (IOException e) { e.printStackTrace(); }
            }
            return st.nextToken();
        }

        int nextInt()       { return Integer.parseInt(next()); }
        long nextLong()     { return Long.parseLong(next()); }
        double nextDouble() { return Double.parseDouble(next()); }

        String nextLine() {
            String str = "";
            try { str = br.readLine(); }
            catch (IOException e) { e.printStackTrace(); }
            return str;
        }
    }
}