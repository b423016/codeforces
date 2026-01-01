import java.util.*;
import java.io.*;

public class digits {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());

        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            String[] input = br.readLine().split(" ");
            long n = Long.parseLong(input[0]);
            int d = Integer.parseInt(input[1]);

            List<Integer> divisors = new ArrayList<>();
            divisors.add(1);

            if (n == 2) {
                if ((2 * d) % 3 == 0) {
                    divisors.add(3);
                }
            } else {
                divisors.add(3);
            }

            if (d == 5) {
                divisors.add(5);
            }

            if (n == 2) {
                if (d == 7) {
                    divisors.add(7);
                }
            } else {
                divisors.add(7);
            }

            int g = gcd(d, 9);
            if (g == 9) {
                divisors.add(9);
            } else if (g == 3) {
                if (n >= 3) {
                    divisors.add(9);
                }
            } else {
                if (n >= 6) {
                    divisors.add(9);
                }
            }

            for (int val : divisors) {
                sb.append(val).append(" ");
            }
            sb.append("\n");
        }

        System.out.print(sb);
    }

    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
}
