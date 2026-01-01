import java.util.*;

public class coint {
    static Map<Long, Long> memo = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            long n = sc.nextLong();
            sb.append(maxCoins(n)).append("\n");
        }
        System.out.print(sb);
    }

    public static long maxCoins(long x) {
        if (x <= 3) {
            return 1;
        }
        if (memo.containsKey(x)) {
            return memo.get(x);
        }
        long splitCoins = 2 * maxCoins(x / 4);
        long result = Math.max(1, splitCoins);
        memo.put(x, result);
        return result;
    }
}
