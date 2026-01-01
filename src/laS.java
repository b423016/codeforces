import java.util.Scanner;

public class laS {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while (t-- > 0) {
            int n = scanner.nextInt();
            int k = scanner.nextInt();
            long x = scanner.nextLong();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }


            long sum=0;
            for (int num : a) {
                sum += num;
            }
            long[] s = new long[n];
            s[n - 1] = a[n - 1];
            for (int i = n - 2; i >= 0; i--) {
                s[i] = s[i + 1] + a[i];
            }
            long[] p = new long[n];
            p[0] = a[0];
            long mp = p[0];
            for (int i = 1; i < n; i++) {
                p[i] = p[i - 1] + a[i];
                if (p[i] > mp) {
                    mp = p[i];
                }
            }
            long cnt = 0;
            if (sum > 0) {
                for (int i = 0; i < n; i++) {
                    long si = s[i];
                    if (si >= x) {
                        cnt += k;
                    } else {
                        long reqd = x - si;
                        if (reqd <= 0) {
                            cnt += k;
                        } else {
                            long c = (reqd + sum - 1) / sum;
                            long valid = Math.max(0, k - c);
                            cnt += valid;
                        }
                    }
                }
            } else {
                for (int i = 0; i < n; i++) {
                    long sum_i = s[i];
                    if (sum_i >= x) {
                        cnt += k;
                    } else {
                        if (sum_i + mp >= x) {
                            cnt += (k - 1);
                        }
                    }
                }
            }
            System.out.println(cnt);
        }
    }
}