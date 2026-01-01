import java.util.*;

public class ii {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int k = sc.nextInt();
            int[] arr = new int[k];
            HashSet<Integer> set = new HashSet<>();

            for (int i = 0; i < k; i++) {
                arr[i] = sc.nextInt();
                set.add(arr[i]);
            }

            int tc = k - 2;
            boolean found = false;
            for (int n = 1; n * n <= tc; n++) {
                if (tc % n == 0) {
                    int m = tc / n;
                    if (set.contains(n) && set.contains(m)) {
                        System.out.println(n + " " + m);
                        found = true;
                        break;
                    }
                    if (set.contains(m) && set.contains(n)) {
                        System.out.println(m + " " + n);
                        found = true;
                        break;
                    }
                }
            }
        }
        sc.close();
    }
}
