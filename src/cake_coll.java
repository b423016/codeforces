import java.io.*;
import java.util.*;

public class cake_coll {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }
    private static void solve(FastReader sc) {
        long n = sc.nextLong();
        long m = sc.nextLong();
        Integer[] a = new Integer[(int)n];
        for(int i = 0 ; i<n ; i++)
        {
            a[i] = sc.nextInt();
        }
        Arrays.sort(a,Collections.reverseOrder());
        long mini = Math.min(n,m);
        long ans = 0;
        for(int i = 0 ; i< mini ; i++){
            ans += a[i]*(m-i);
        }
        System.out.println(ans);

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