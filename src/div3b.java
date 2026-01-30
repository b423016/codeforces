import java.io.*;
import java.util.*;

public class div3b {
    public static void main(String[] args) {
        FR sc = new FR();
        int t = sc.ni();
        while (t-- > 0) sol(sc);
    }

    static void sol(FR sc) {
        int n = sc.ni();
        String s = sc.ns();

        int ones = 0, last = -1, add = 0;

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '1') {
                ones++;
                if (last == -1) {
                    add += (i + 1) / 3;
                } else {
                    add += (i - last - 1) / 3;
                }
                last = i;
            }
        }

        if (ones == 0) {
            System.out.println((n + 2) / 3);
        } else {
            add += (n - 1 - last + 1) / 3;
            System.out.println(ones + add);
        }
    }

    static class FR {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        String ns() {
            while (st == null || !st.hasMoreTokens()) {
                try {
                    String l = br.readLine();
                    if (l == null) return null;
                    st = new StringTokenizer(l);
                } catch (IOException e) {
                }
            }
            return st.nextToken();
        }

        int ni() {
            return Integer.parseInt(ns());
        }
    }
}
