import java.util.*;

public class tnt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();  // Number of test cases
        StringBuilder result = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();  // Number of boxes
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            // Step 1: Sort the array
            Arrays.sort(a);

            // Step 2: Calculate prefix and suffix sums
            long[] prefix = new long[n + 1];
            long[] suffix = new long[n + 1];
            for (int i = 0; i < n; i++) {
                prefix[i + 1] = prefix[i] + a[i];
            }
            for (int i = n - 1; i >= 0; i--) {
                suffix[n - i] = suffix[n - i - 1] + a[i];
            }

            // Step 3: Find the maximum absolute difference
            long maxDifference = 0;
            for (int k = 1; k <= n / 2; k++) {
                long difference = suffix[k] - prefix[k];
                maxDifference = Math.max(maxDifference, difference);
            }

            // Append the result for the current test case
            result.append(maxDifference).append("\n");
        }

        // Print all results
        System.out.print(result);
        sc.close();
    }
}
