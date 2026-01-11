import java.io.*;
import java.util.*;

public class primegcd {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }

    private static void solve(FastReader sc) {
        int n = sc.nextInt();
        long[] a = new long[n];
        for(int i = 0 ; i < n; i++){
            a[i] = sc.nextLong();
        }
        long g = 0 ;
        for(int i = 0; i< n ; i++){
            if(i == 0)
                g = a[0];
            else
                g = gcd(g,a[i]);
        }
        for(int p = 2 ;; p++){
            if(ispr(p)){
                if(g%p != 0) {
                    System.out.println(p);
                    return;
                }
            }
        }
        //System.out.println(-1);
    }
    private static long gcd(long g, long x){
        while(x != 0){
            long temp = x;
            x = g % x;
            g = temp;
        }
        return g;
    }
    private static boolean ispr(long n) {
        if (n <= 1) return false;
        for (long i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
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