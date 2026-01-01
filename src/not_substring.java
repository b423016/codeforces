import java.io.*;
import java.util.*;

public class not_substring {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }
    private static void solve(FastReader sc) {
        String s = sc.next();
        int n = s.length();
        StringBuilder sb1 = new StringBuilder();
        for(int i = 0; i<n ; i++) sb1.append("()");
        StringBuilder sb2 = new StringBuilder();
        for(int i = 0; i<n ; i++) sb2.append("(");
        for(int i = 0; i<n ; i++) sb2.append(")");
        String t1 = sb1.toString();
        String t2 = sb2.toString();
        if(!t2.contains(s))
        {
            System.out.println("Yes");
            System.out.println(t2);
        }
        else if(!t1.contains(s))
        {
            System.out.println("Yes");
            System.out.println(t1);
        }
        else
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