import java.io.*;
import java.util.*;

public class needle {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }
    private static void solve(FastReader sc) {
        String s = sc.next();
        String t = sc.next();
        int[] freqs = new int[26];
        int[] freqt = new int[26];
        for(char c : s.toCharArray()){
            freqs[c-'a']++;
        }
        for(char c : t.toCharArray()){
            freqt[c-'a']++;
        }
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i< 26;  i++)
        {
            if(freqt[i] < freqs[i]) {
                System.out.println("Impossible");
                return;
            }
            int diff = freqt[i] - freqs[i];
            for( int k = 0; k< diff; k++)
                sb.append((char) ('a' + i));
        }
        int i =0 ;
        int j = 0;
        StringBuilder res = new StringBuilder();
         while(i < s.length() && j< sb.length()){
             if(sb.charAt(j) < s.charAt(i)){
                 res.append(sb.charAt(j));
                 j++;
             }
             else {
                 res.append(s.charAt(i));
                 i++;
             }
         }
        while (i < s.length()) {
            res.append(s.charAt(i++));
        }
        while (j < sb.length()) {
            res.append(sb.charAt(j++));
        }
        System.out.println(res.toString());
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