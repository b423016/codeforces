import java.io.*;
import java.util.*;

public class boundary {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            boolean[] check = new boolean[n];

            int mini = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                if (a[i] <= mini) {
                    check[i] = true;
                    mini = a[i];
                }
            }
            int maxi = Integer.MIN_VALUE;
            for (int i = n - 1; i >= 0; i--) {
                if (a[i] >= maxi) {
                    check[i] = true;
                    maxi = a[i];
                }
            }

            int count = 0;
            for (boolean b : check) {
                if (b) count++;
            }

            System.out.println(count);
        }
    }

    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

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
    }
}
