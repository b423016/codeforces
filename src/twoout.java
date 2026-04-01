import java.io.*;
import java.util.*;

public class twoout {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }

    private static void solve(FastReader sc) {
        int n = sc.nextInt();
        int[] a = new int[n];
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            map.put(a[i], map.getOrDefault(a[i], 0) + 1);
        }

        int val1 = -1;
        int val2 = -1;
        for (int key : map.keySet()) {
            if (map.get(key) >= 2) {
                if (val1 == -1) {
                    val1 = key;
                } else {
                    val2 = key;
                    break;
                }
            }
        }
        if (val2 == -1) {
            System.out.println("-1");
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (int x : a) {
            if (x == val1) {
                sb.append("2 ");
                val1 = -1;
            } else if (x == val2) {
                sb.append("3 ");
                val2 = -1;
            } else {
                sb.append("1 ");
            }
        }
        System.out.println(sb);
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
    }
}