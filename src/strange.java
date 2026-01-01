import java.io.*;
import java.util.*;

public class strange {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }
    private static void solve(FastReader sc) {
        int n = sc.nextInt();
        int m = sc.nextInt();
        Integer[] k = new Integer[n];
        long[] c = new long[m+1];
        for(int i = 0; i<n;i++){
            k[i] = sc.nextInt();
        }
        for(int i = 0; i<m;i++){
            c[i+1] = sc.nextInt();
        }
        Arrays.sort(k, Collections.reverseOrder());
        long cost = 0 ;
        int j =1;
        for(int i = 0; i<n ; i++){
            if(j <= k[i] && c[j] <= c[k[i]]){
                cost += c[j];
                j++;
            }
            else
                cost += c[k[i]];
        }
        System.out.println(cost);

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