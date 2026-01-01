import java.io.*;
import java.util.*;

public class one {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc, out);
        }
        
        out.close(); 
    }
    private static void solve(FastReader sc, PrintWriter out) {
        int n = sc.nextInt();
        ArrayList<Integer> a = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            a.add(sc.nextInt());
        }
        Collections.sort(a);
        boolean canWin = true;

        for (int i = 1; i < n - 1; i += 2) { 
            if (!a.get(i).equals(a.get(i + 1))) {
                canWin = false;
                break; 
            }
        }
        if (canWin) {
            out.println("YES");
        } else {
            out.println("NO");
        }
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