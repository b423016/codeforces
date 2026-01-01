import java.io.*;
import java.util.*;

public class equalize {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            if(solve(sc))
                System.out.println("Yes");
            else
                System.out.println("No");
        }
    }
    public static void util(int x , Map<Integer,Integer> mp){
        int i = 2;
        while(i*i<=x){
            while(x%i == 0){
                mp.put(i,mp.getOrDefault(i,0)+1);
                x /=i;
            }
            i++;
        }
        if(x>1) mp.put(x , mp.getOrDefault(x ,0)+1);
    }
    private static boolean solve(FastReader sc) {
        int n = sc.nextInt();
        Map<Integer,Integer> mp = new HashMap<>();
        for(int i = 0; i< n; i++){
            int x = sc.nextInt();
            util(x,mp);
        }
        for(int cnt : mp.values()){
            if(cnt % n !=0) return false;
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