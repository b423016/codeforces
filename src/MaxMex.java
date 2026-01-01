import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class MaxMex {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt(); // Number of test cases

        while (t-- > 0) {
            int n = scanner.nextInt(); // Length of the array
            int x = scanner.nextInt(); // The integer to be used in the operation
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }

            System.out.println(findMaxMex(a, x));
        }

        scanner.close();
    }

    private static int findMaxMex(int[] a, int x) {
        Map<Integer, Integer> remainderCount = new HashMap<>();
        for (int num : a) {
            int remainder = num % x;
            remainderCount.put(remainder, remainderCount.getOrDefault(remainder, 0) + 1);
        }

        int mex = 0;
        while (true) {
            int remainder = mex % x;
            if (remainderCount.containsKey(remainder) && remainderCount.get(remainder) > 0) {
                remainderCount.put(remainder, remainderCount.get(remainder) - 1);
                mex++;
            } else {
                break;
            }
        }

        return mex;
    }
}
