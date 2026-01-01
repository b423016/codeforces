import java.util.Arrays;
import java.util.Scanner;

public class dolce {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while (t-- > 0) {
            int n = scanner.nextInt();
            int x = scanner.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }
            Arrays.sort(a);

            long sum = 0;
            for (int i = 0; i < n; i++) {
                sum += a[i];
            }

            long prevDay = -1;
            long ans = 0;
            for (int i = n - 1; i >= 0; i--) {
                long curDay = (x - sum >= 0) ? (x - sum) / (i + 1) : -1;
                ans += (i + 1) * (curDay - prevDay);
                prevDay = curDay;
                sum -= a[i];
            }
            System.out.println(ans);
        }
        scanner.close();
    }
}
