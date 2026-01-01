import java.util.*;

public class mex {
    public static void solve(Scanner in) {
        int t = in.nextInt();

        while (t-- > 0) {
            int n = in.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = in.nextInt();
            }

            System.out.println(minOperations(a));
        }
    }

    private static int minOperations(int[] a) {
        if (isAllZeros(a)) {
            return 0;
        }

        if (isAllNonZero(a)) {
            return 1;
        }

        int start = 0, end = a.length - 1;
        while (start < a.length && a[start] == 0) start++;
        while (end >= 0 && a[end] == 0) end--;

        if (start > end) {
            return 0;
        }

        boolean canDoInOne = true;
        for (int i = start; i <= end; i++) {
            if (a[i] == 0) {
                canDoInOne = false;
                break;
            }
        }
        if (canDoInOne) {
            return 1;
        }

        return 2;
    }

    private static boolean isAllZeros(int[] a) {
        for (int x : a) {
            if (x != 0) return false;
        }
        return true;
    }

    private static boolean isAllNonZero(int[] a) {
        for (int x : a) {
            if (x == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        solve(in);
        in.close();
    }
}
