import java.util.*;
public class min_ops {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {
            long n = sc.nextLong();
            long k = sc.nextLong();
            System.out.println(calculateOps(n, k));
        }
        sc.close();
    }
    private static long calculateOps(long n, long k) {
        if (k == 1) return n;
        long ops = 0;
        while (n > 0) {
            ops += n % k;
            n /= k;
        }
        return ops;
    }
}