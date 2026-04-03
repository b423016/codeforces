import java.io.*;
import java.util.*;

public class nmaze {
    static final String[] perms12 = {
            "",
            "12", "21"
    };

    static final String[] perms123 = {
            "",
            "123", "132", "213", "231", "312", "321"
    };

    static final String[] perms1234 = {
            "",
            "1234", "1243", "1324", "1342", "1423", "1432",
            "2134", "2143", "2314", "2341", "2413", "2431",
            "3124", "3142", "3214", "3241", "3412", "3421",
            "4123", "4132", "4213", "4231", "4312", "4321"
    };

    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }

    private static void solve(FastReader sc) {
        int n = sc.nextInt();
        int j = sc.nextInt();
        int k = sc.nextInt();

        String codeJ = "";
        String codeK = "";
        if (n == 12) {
            codeJ = perms12[j];
            codeK = perms12[k];
        } else if (n == 123) {
            codeJ = perms123[j];
            codeK = perms123[k];
        } else if (n == 1234) {
            codeJ = perms1234[j];
            codeK = perms1234[k];
        }
        int a = 0;
        int len = codeJ.length();
        for (int i = 0; i < len; i++) {
            if (codeJ.charAt(i) == codeK.charAt(i)) {
                a++;
            }
        }
        int b = len - a;
        System.out.println(a + "A" + b + "B");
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