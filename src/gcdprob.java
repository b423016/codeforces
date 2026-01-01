import java.util.*;

public class gcdprob {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            long l = sc.nextLong();
            long r = sc.nextLong();
            long G = sc.nextLong();
            long L = (l + G - 1) / G;
            long R = r / G;
            if (L > R) {
                sb.append("-1 -1\n");
                continue;
            }
            if (L == R) {
                if (L * G == G) {
                    sb.append(G).append(" ").append(G).append("\n");
                } else {
                    sb.append("-1 -1\n");
                }
                continue;
            }
            if (L == 1) {
                sb.append(G).append(" ").append(R * G).append("\n");
                continue;
            }
            long bestA = -1, bestB = -1;
            for (long x = R; x >= L + 1 && x > R - 500; x--) {
                if (gcd(L, x) == 1) {
                    bestA = L * G;
                    bestB = x * G;
                    break;
                }
            }
            if (bestA == -1) {
                sb.append("-1 -1\n");
            } else {
                sb.append(bestA).append(" ").append(bestB).append("\n");
            }
        }
        System.out.print(sb);
    }
    public static long gcd(long a, long b) {
        while (b != 0) {
            long t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}
