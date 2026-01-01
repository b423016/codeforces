import java.util.*;
import java.io.*;

public class gcddifference {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int t = Integer.parseInt(br.readLine());

        while (t-- > 0) {
            String[] line = br.readLine().split(" ");
            int n = Integer.parseInt(line[0]);
            int l = Integer.parseInt(line[1]);
            int r = Integer.parseInt(line[2]);

            int[] result = new int[n];
            boolean possible = true;

            for (int i = 1; i <= n; i++) {
                int k = (l + i - 1) / i;
                if (k * i > r) {
                    possible = false;
                    break;
                }
                result[i - 1] = k * i;
            }

            if (possible) {
                sb.append("YES\n");
                for (int i = 0; i < n; i++) {
                    sb.append(result[i]).append(" ");
                }
                sb.append("\n");
            } else {
                sb.append("NO\n");
            }
        }

        System.out.print(sb);
    }
}
