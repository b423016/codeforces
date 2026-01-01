import java.io.*;
import java.util.*;

public class wh {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();

        int T = Integer.parseInt(br.readLine().trim());

        for (int tc = 1; tc <= T; tc++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long N = Long.parseLong(st.nextToken());
            long M = Long.parseLong(st.nextToken());

            String ans = "NO";

            if (N >= M) {
                long upper = 2 * M - 2;
                if (N <= upper) ans = "YES";
                else if (N >= 2 * M && (N - 2 * M) % 2 == 0) ans = "YES";
            }

            out.append("Case #").append(tc).append(": ").append(ans).append("\n");
        }

        System.out.print(out.toString());
    }
}
