import java.util.Scanner;

public class battle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            String s = scanner.next();
            int[] v = new int[n];

            // Convert binary string to integer array
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '1') {
                    v[i] = 1;
                }
            }

            boolean win = false;

            // Check if there is equalize '1' at either end of the array
            if (v[0] == 1 || v[n - 1] == 1) {
                win = true;
            }

            // Check for adjacent '1's
            for (int i = 1; i < n; i++) {
                if (v[i] == 1 && v[i - 1] == 1) {
                    win = true;
                    break; // Early exit if win condition is met
                }
            }

            System.out.println(win ? "YES" : "NO");
        }

        scanner.close();
    }
}
