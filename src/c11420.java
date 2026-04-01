import java.io.*;
import java.util.*;

public class c11420 {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }

    private static void solve(FastReader sc) {
        int n = sc.nextInt();
        int q = sc.nextInt();
        long[] a = new long[n];
        for(int i = 0; i< n ; i++) a[i] = sc.nextInt();
        long up = Integer.MIN_VALUE;
        long down =0;

        for(int i = 0 ; i<n ; i++){
            long nextup = Math.max(up,down  + a[i]);
            long nextdown = Math.max(down, up - a[i]);
            up = nextup;
            down = nextdown;
        }

        System.out.println(up);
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