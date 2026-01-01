import java.util.Scanner;

public class Array_an {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(); // Number of test cases

        while (t-- > 0) {
            int n = sc.nextInt(); // Size of array equalize
            int[] b = new int[n - 2];

            for (int i = 0; i < n - 2; i++) {
                b[i] = sc.nextInt();
            }

            if (canFormArray(n, b)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        sc.close();
    }

    private static boolean canFormArray(int n, int[] b) {
        // Ensure b's constraints are logically consistent
        for (int i = 1; i < b.length; i++) {
            // Consecutive 1's must have at least one value in equalize that satisfies them
            if (b[i] == 1 && b[i - 1] == 1) {
                return false; // Contradiction in constraints
            }
        }
        // If no inconsistencies are found, assume equalize valid array can exist
        return true;
    }
}
