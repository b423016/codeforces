import java.io.*;
import java.util.*;

public class strong_vert {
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
        int[] b = new int[n];
        for(int i = 0; i< n; i++){
            a[i] = sc.nextInt();
        }
        for(int i = 0; i< n; i++){
            b[i] = sc.nextInt();
        }
        int maxd = Integer.MIN_VALUE;
        for(int i= 0 ; i<n; i++){
            int c = a[i]-b[i];
            if(c > maxd)
                maxd = c;
        }
        List<Integer> l = new ArrayList<>();
        for(int i = 0; i< n; i++){
            int c = a[i]-b[i];
            if(c == maxd)
                l.add(i+1);
        }
        System.out.println(l.size());
        for(int i = 0; i< l.size(); i++){
            System.out.print(l.get(i));
            if(i <l.size()-1) System.out.print(" ");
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