import java.util.Scanner;
import java.util.Arrays;

public class perpendicular{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] v = new int[n];
            int oddsum = 0, evensum = 0;

            for (int i = 0; i < n; i++) {
                if (i == 0) v[i] = 6;
                else v[i] = 3;
            }

            for (int i = 0; i < n; i++) {
                if (i % 2 == 0) evensum += v[i];
                else oddsum += v[i];
            }

            int i = 1;
            while (oddsum != evensum && i < n) {
                oddsum += 3;
                v[i] += 3;
                i += 2;
            }

            int[] reversedV = new int[n];
            for (int j = 0; j < n; j++) {
                reversedV[j] = v[n - 1 - j];
            }

            StringBuilder result = new StringBuilder();
            for (int element : reversedV) {
                result.append(element);
            }

            if (oddsum != evensum) {
                System.out.println(-1);
            } else {
                System.out.println(result);
            }
        }
        scanner.close();
    }
}