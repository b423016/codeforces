import java.io.*;
import java.util.*;

public class twobinary {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }

    private static void solve(FastReader sc) {
        String a = sc.next();
        String b = sc.next();
        int n = a.length();
        for(int i = 0 ; i<n-1 ; i++){
            if(a.charAt(i) == '0' && b.charAt(i) == '0' && a.charAt(i + 1) == '1' && b.charAt(i + 1) == '1') {
                System.out.println("Yes");
                return;
            }
        }
        System.out.println("No");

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