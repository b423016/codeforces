import java.io.*;
import java.util.*;

public class chemistry {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }
    private static void solve(FastReader sc) {
        int n= sc.nextInt();
        int k= sc.nextInt();
        String s = sc.next();
        int[] freq = new int [26];
        for(char c : s.toCharArray())
            freq[c-'a']++;
        int odd = 0;
        for(int i = 0; i<26;i++){
            if((freq[i] & 1)==1) odd++;
        }
        int tar = (n-k)%2;
        int mind = Math.max(0,odd-tar);
        if(k >= mind) System.out.println("Yes");
        else System.out.println("NO");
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