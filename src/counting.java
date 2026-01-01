import java.util.*;
public class counting {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            long x = sc.nextLong();
            long y = sc.nextLong();

            long[] arr = new long[n];
            long sum = 0;
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextLong();
                sum += arr[i];
            }

            Arrays.sort(arr);

            long L = sum - y;
            long R = sum - x;

            long ans = cpu(arr, R) - cpu(arr, L - 1);
            System.out.println(ans);
        }

        sc.close();
    }

    public static long cpu(long[] arr, long val) {
        long count = 0;
        int l = 0, r = arr.length - 1;
        while (l < r) {
            if (arr[l] + arr[r] <= val) {

                count += (r - l);
                l++;
            } else {
                r--;
            }
        }

        return count;
    }
}