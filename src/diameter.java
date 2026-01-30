import java.io.*;
import java.util.*;

public class diameter {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }

    private static void solve(FastReader sc) {
                int n = sc.nextInt();
                int m = sc.nextInt();
                int k = sc.nextInt();

                long me = (long) n * (n - 1) / 2;
                if (me < m || m < n - 1) {
                    System.out.println("NO");
                    return;
                }

                if (n == 1) {
                    if (k > 1) {
                        System.out.println("YES");
                    } else {
                        System.out.println("NO");
                    }
                } else if (m < me) {
                    if (k > 3) {
                        System.out.println("YES");
                    } else {
                        System.out.println("NO");
                    }
                } else {
                    if (k > 2) {
                        System.out.println("YES");
                    } else {
                        System.out.println("NO");
                    }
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