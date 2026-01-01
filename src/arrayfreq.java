import java.util.Scanner;

public class arrayfreq {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        StringBuilder result = new StringBuilder();

        while (t-- > 0) {
            long k = scanner.nextLong();
            long l1 = scanner.nextLong();
            long r1 = scanner.nextLong();
            long l2 = scanner.nextLong();
            long r2 = scanner.nextLong();

            long count = 0;

            for (long x = l1; x <= r1; x++) {
                if (x > r2) break;

                long y = x;
                while (y <= r2) {
                    if (y >= l2) count++;
                    if (y > r2 / k) break;
                    y *= k;
                }
            }

            result.append(count).append("\n");
        }

        System.out.print(result);
        scanner.close();
    }
}
