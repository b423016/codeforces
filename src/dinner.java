import java.io.*;
import java.util.*;

public class dinner {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(in.readLine().trim());
        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            int n = Integer.parseInt(in.readLine().trim());
            StringTokenizer st = new StringTokenizer(in.readLine());
            int a1 = Integer.parseInt(st.nextToken());
            int x = Math.abs(a1);

            // count how many of the other n−1 elements have |ai| < |a1|
            int cntSmall = 0;
            for (int i = 1; i < n; i++) {
                if (Math.abs(Integer.parseInt(st.nextToken())) < x) {
                    cntSmall++;
                }
            }

            // You can succeed iff cntSmall ≤ floor(n/2)
            out.append(cntSmall <= (n / 2) ? "YES\n" : "NO\n");
        }
        System.out.print(out);
    }
}
