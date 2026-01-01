import java.util.*;

public class fail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long n = sc.nextLong();
            int m = sc.nextInt();
            int k = sc.nextInt();
            int[] a = new int[m];
            for (int i = 0; i < m; i++) {
                a[i] = sc.nextInt();
            }
            int[] kq = new int[k];
            for (int i = 0; i < k; i++) {
                kq[i] = sc.nextInt();
            }
            long uc = n - k;
            StringBuilder sb = new StringBuilder(m);

            if (uc == 0) {
                sb.append("1".repeat(m));
            } else if (uc == 1) {
                boolean[] known = new boolean[(int)n + 1];
                for (int q : kq) {
                    known[q] = true;
                }
                int uq = -1;
                for (int idx = 1; idx <= n; idx++) {
                    if (!known[idx]) {
                        uq = idx;
                        break;
                    }
                }
                for (int i = 0; i < m; i++) {
                    if (a[i] == uq) {
                        sb.append('1');
                    } else {
                        sb.append('0');
                    }
                }
            } else {
                for (int i = 0; i < m; i++) {
                    sb.append('0');
                }
            }
            System.out.println(sb.toString());
        }

        sc.close();
    }
}