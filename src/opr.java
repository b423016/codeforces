import java.util.Scanner;

public class opr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }
            long ans = sumArray(a);
            while (n > 1) {
                n--;
                long[] newA = new long[n];
                for (int i = 0; i < n; i++) {
                    newA[i] = a[i + 1] - a[i];
                }
                a = newA;

                ans = Math.max(ans, Math.abs(sumArray(a)));
            }
            System.out.println(ans);
        }
    }

    public static long sumArray(long[] array) {
        long sum = 0;
        for (long num : array) {
            sum += num;
        }
        return sum;
    }
}
