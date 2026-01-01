import java.util.*;

public class SakuroSimple {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();

        while (t-- > 0) {
            int n = s.nextInt();
            int[] p = new int[n];
            boolean[] v = new boolean[n];

            for (int i = 0; i < n; i++) {
                p[i] = s.nextInt() - 1;
            }

            int swaps = 0;
            for (int i = 0; i < n; i++) {
                if (!v[i]) {
                    int len = 0, cur = i;

                    while (!v[cur]) {
                        v[cur] = true;
                        cur = p[cur];
                        len++;
                    }
                    if (len > 1) {
                        swaps += (len - 1) / 2;
                    }
                }
            }
            System.out.println(swaps);
        }
    }
}
