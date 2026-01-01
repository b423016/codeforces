import java.io.*;
import java.util.*;

public class placement {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }
    private static void solve(FastReader sc) {
        int n = sc . nextInt();
        int W = sc.nextInt();
        TreeMap<Integer,Integer> mp = new TreeMap<>();
        for(int i = 1 ; i<=n ; i++){
            int w = sc.nextInt();
            mp.put(w,mp.getOrDefault(w,0)+1);
        }
        int ht = 0;
        int placed = 0;

        while(placed < n ){
            ht++;
            int spl = W;
            while(true){
                Integer lar = mp.floorKey(spl);
                if(lar == null) break;
                spl -= lar;
                placed++;
                int nc = mp.get(lar)-1;
                if(nc == 0){
                    mp.remove(lar);
                }
                else mp.put(lar , nc);
            }
        }
        System.out.println(ht);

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