import java.io.*;
import java.util.*;

public class divisible {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }
    private static void solve(FastReader sc) {
        int n = sc.nextInt();
        long x = sc.nextLong();
        long y = sc.nextLong();
        long cnt = 0 ;
        Map<Long,Map<Long,Long>> mp = new HashMap<>();
        for(int i = 0; i< n; i++){
            long curr = sc.nextLong();
            long remx = curr%x;
            long remy = curr%y;
            long prevx = (x-remx)%x;
            long prevy = remy;
            if(mp.containsKey(prevx)){
                Map<Long,Long> mp1 = mp.get(prevx);
                cnt += mp1.getOrDefault(prevy,0L);
            }
            mp.computeIfAbsent(remx , k-> new HashMap<>());
            Map<Long,Long> mp2 = mp.get(remx);
            mp2.put(remy, mp2.getOrDefault(remy,0L)+1);
        }
        System.out.println(cnt);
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