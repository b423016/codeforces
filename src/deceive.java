import java.util.Scanner;

public class deceive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            int dashCount = 0;
            int underscoreCount = 0;

            for (int i = 0; i < n; i++) {
                char ch = s.charAt(i);
                if (ch == '-') {
                    dashCount++;
                } else if (ch == '_') {
                    underscoreCount++;
                }
            }

            // If we have fewer than 2 dashes, we cannot form "-_-"
            if (dashCount < 2) {
                System.out.println(0);
                continue;
            }

            // Best arrangement: group all underscores in the middle.
            // Let L = floor(dashCount / 2) and R = dashCount - L (i.e., ceil(dashCount / 2))
            int leftDashes = dashCount / 2;
            int rightDashes = dashCount - leftDashes;

            // Each underscore contributes leftDashes * rightDashes
            // Total subsequences = underscoreCount * leftDashes * rightDashes
            long result = (long) underscoreCount * leftDashes * rightDashes;
            System.out.println(result);
        }

        sc.close();
    }
}
