import java.util.Scanner;

public class notes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();  // Number of test cases

        while (t-- > 0) {
            int n = scanner.nextInt();  // Number of notes in the melody
            int[] notes = new int[n];

            for (int i = 0; i < n; i++) {
                notes[i] = scanner.nextInt();
            }

            boolean isPerfect = true;
            for (int i = 1; i < n; i++) {
                int interval = Math.abs(notes[i] - notes[i - 1]);
                if (interval != 5 && interval != 7) {
                    isPerfect = false;
                    break;
                }
            }

            System.out.println(isPerfect ? "YES" : "NO");
        }

        scanner.close();
    }
}
