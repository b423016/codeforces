import java.util.Scanner;
import java.util.Arrays;

public class gift {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt(); // Number of test cases

        while (t-- > 0) {
            int n = sc.nextInt(); // Length of array
            int[] a = new int[n];

            // Reading the array
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            // Sorting the array
            Arrays.sort(a);

            // The minimum element is the first element in sorted array
            int minElement = a[0];

            // Calculate the total sum of the array
            int totalSum = 0;
            for (int i = 0; i < n; i++) {
                totalSum += a[i];
            }

            // The score is totalSum - n * minElement
            int score = totalSum - n * minElement;

            // Output the result for the current test case
            System.out.println(score);
        }

        sc.close();
    }
}
