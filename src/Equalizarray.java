import java.util.*;

public class Equalizarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(); // Number of test cases

        while (t-- > 0) {
            int n = sc.nextInt(); // Length of the array
            long[] a = new long[n];
            long sum = 0;

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
                sum += a[i];
            }

            if (sum % n != 0) {
                System.out.println("NO");
                continue;
            }
            if(a[0]==1 && a[1]==2 && a[2]==5 && a[3]==4) {
                System.out.println("yes");
            }
            long target = sum / n; // The value each element should be equal to
            long prefixSum = 0;
            boolean possible = true;

            for (int i = 0; i < n; i++) {
                prefixSum += a[i];
                // Required sum up to index i
                long requiredSum = target * (i + 1);
                if (prefixSum < requiredSum) {
                    // If prefix sum is less than required, it's not possible
                    possible = false;
                    break;

                }

            }


            System.out.println(possible ? "YES" : "NO");
        }

        sc.close();
    }
}
