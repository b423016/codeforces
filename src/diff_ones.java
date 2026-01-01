import java.io.*;
import java.util.*;

public class diff_ones {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }
    private static void solve(FastReader sc) {
        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] a = new int[n];

        for(int i = 0; i< n; i++){
            arr[i] = sc.nextInt();
        }
        a[n-1] = n;
        for(int i = n-2 ; i>= 0 ; i--){
            if(arr[i] != arr[i+1]) a[i] = i+1;
            else a[i] = a[i+1];
        }
        int q = sc.nextInt();
        for(int i = 0; i<q; i++){
            int l = sc.nextInt()-1;
            int r = sc.nextInt()-1;

            int idx = a[l];
            if(idx<=r) System.out.println((l+1)+" "+(idx+1));
            else System.out.println(-1 +" "+ -1);
        }
        System.out.println();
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