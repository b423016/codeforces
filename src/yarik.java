import java.util.*;

public class yarik {
    public static void solve(Scanner sc) {
        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int ans = a[0];
        int mn = Math.min(0, a[0]);
        int sum = a[0];

        for (int i = 1; i < n; i++) {
            if (Math.abs(a[i] % 2) == Math.abs(a[i - 1] % 2)) {
                mn = 0;
                sum = 0;
            }
            sum += a[i];
            ans = Math.max(ans, sum - mn);
            mn = Math.min(mn, sum);
        }

        System.out.println(ans);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tc = sc.nextInt();
        for (int t = 1; t <= tc; t++) {
            solve(sc);
        }
        sc.close();
    }
}
