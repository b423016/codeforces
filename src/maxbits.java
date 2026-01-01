import java.io.*;
import java.util.*;

public class maxbits {
    static class Pair {
        int first, second;
        Pair(int first, int second) {
            this.first = first;
            this.second = second;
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
    }

    public static void main(String[] args) {
        FastReader sc = new FastReader();
        StringBuilder out = new StringBuilder();

        int T = sc.nextInt();

        while (T-- > 0) {
            String s = sc.next();
            String a = "";
            Pair pa = new Pair(0, 0);
            Pair pb = new Pair(0, 0);

            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) == '1') {
                    a = s.substring(i);
                    pa = new Pair(i, s.length() - 1);
                    break;
                }
            }

            if (a.isEmpty()) {
                out.append("1 1 1 1\n");
            } else {
                int blen = 0, st = 0;

                for (int i = 0; i < a.length(); i++) {
                    if (a.charAt(i) == '0') {
                        st = i;
                        blen = a.length() - i;
                        break;
                    }
                }

                if (blen == 0) {
                    for (int i = 0; i < s.length(); i++) {
                        if (s.charAt(i) == '0') {
                            pb = new Pair(i, i);
                            break;
                        }
                    }
                } else {
                    pb = new Pair(0, 0);
                    String ans = a;

                    for (int i = 0; i + blen <= s.length(); i++) {
                        StringBuilder now = new StringBuilder(a);

                        for (int j = i; j < i + blen; j++) {
                            int idx = j - i + st;
                            now.setCharAt(idx, (char)(((now.charAt(idx) - '0') ^ (s.charAt(j) - '0')) + '0'));
                        }

                        if (now.toString().compareTo(ans) > 0) {
                            ans = now.toString();
                            pb = new Pair(i, i + blen - 1);
                        }
                    }
                }

                out.append(pa.first + 1).append(" ").append(pa.second + 1)
                        .append(" ").append(pb.first + 1).append(" ").append(pb.second + 1).append("\n");
            }
        }

        System.out.print(out);
    }
}