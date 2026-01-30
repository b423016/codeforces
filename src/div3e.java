import java.io.*;
import java.util.*;

public class div3e {
    // Helper class for a column of houses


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
        int maxi = Integer.MIN_VALUE;
        int mini = Integer.MAX_VALUE;
        for(int i = 0 ; i< n ; i++){
            a[i] = sc.nextInt();
            if(a[i] < mini) mini = a[i];
            if(a[i] > maxi) maxi = a[i];
        }
        int[] b = a.clone();
        Arrays.sort(b);
        boolean s = true;
        for(int i = 0; i<n; i++){
            if(a[i] != b[i])
            {
                s = false;
                break;
            }
        }
        if(s){
            System.out.println(-1);
        }
        int ans = Integer.MAX_VALUE;
        for(int i = 0 ; i < n ; i++) {
            if (a[i] != b[i]) {
                int kn = Math.max(a[i] - mini, maxi - a[i]);
                ans = Math.min(ans, kn);
            }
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