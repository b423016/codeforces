import java.util.*;

public class superultra {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder result = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();

            // Handling edge cases for n = 2 and n = 3, where no valid permutation exists
            if (n == 2 || n == 3 || n == 4) {
                result.append("-1\n");
                continue;
            }

            // Generate the permutation
            List<Integer> perm = new ArrayList<>();

            // Step 1: Add even numbers in descending order
            for (int i = n; i > 0; i--) {
                if (i % 2 == 0) {
                    perm.add(i);
                }
            }

            // Step 2: Add odd numbers in descending order
            for (int i = n; i > 0; i--) {
                if (i % 2 != 0) {
                    perm.add(i);
                }
            }

            // Convert the list to the required output format
            for (int num : perm) {
                result.append(num).append(" ");
            }
            result.append("\n");
        }

        // Print the final result for all test cases
        System.out.print(result);
        sc.close();
    }
}
