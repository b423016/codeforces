import java.io.*;
import java.util.*;

public class perms {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }

    private static void solve(FastReader sc) {
        int n = sc.nextInt();
        int[] p = new int[n+1];
        for(int i = 1 ; i<= n; i++) p[i] = sc.nextInt();
        //int[] d = new int[n+1];
        // precompute the perms
        int[] cyc = new int[n+1];
        int[] size = new int[n+1];
        int cycle = 0;
        for(int i = 1 ; i<= n; i++){
            if(cyc[i] == 0){
                cycle++;
                int curr = i, len = 0;
                while(cyc[curr] == 0){
                    cyc[curr] = cycle;
                    curr = p[curr];
                    len++;
                }
                size[cycle] = len;
            }
        }
        int cost = 0;
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i< n; i++){
            int tar = sc.nextInt();
            int c = cyc[tar];
            cost += size[c];
            size[c] = 0;
            sb.append(cost).append(" ");
        }
        System.out.println(sb);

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