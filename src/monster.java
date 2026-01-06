import java.io.*;
import java.util.*;

public class monster {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }

    private static void solve(FastReader sc) {
        int n = sc.nextInt();
        long k = sc.nextInt();
        long[] health = new long[n];
        for(int i = 0 ; i< n; i++){
            health[i] = sc.nextLong();
        }
        long[][] monster = new long[n][2];
        for(int i = 0; i < n; i++){
            long pos = sc.nextLong();
            monster[i][0] = Math.abs(pos);
            monster[i][1] = health[i];
        }
        Arrays.sort(monster, Comparator.comparingLong(a -> a[0]));
        long tot = 0;
        boolean pos = true;
        for(long[] m : monster){
            long dist = m[0];
            long hp = m[1];
            tot += hp;
            if(tot > (dist * k) ){
                pos = false;
                break;
            }
        }
        System.out.println(pos ? "Yes" : "No");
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