import java.io.*;
import java.util.*;

public class asuna {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }

    private static void solve(FastReader sc) {
        int n = sc.nextInt();
        int[] a = new int[n];
        long sum = 0;
        int cnt = 0;
        int maxi = 0;
        for(int i = 0 ; i< n ;i++){
            a[i] = sc.nextInt();
            sum += a[i];
            maxi = Math.max(maxi,a[i]);
            if(a[i]%2 != 0)
                cnt++;
        }
        if(cnt == 0 || cnt == n)
            System.out.println(maxi);
        else
            System.out.println(sum - (cnt -1));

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