import java.util.Scanner;
public class notcatch
{
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            int t = scanner.nextInt();

            while (t-- > 0) {
                int n = scanner.nextInt();
                int m = scanner.nextInt();
                String x = scanner.next();
                String s = scanner.next();

                System.out.println(solve(x, s));
            }

            scanner.close();
        }
        private static int solve(String x, String s) {
            if (x.contains(s)) return 0;

            StringBuilder sb = new StringBuilder(x);
            for (int i = 1; i <= 6; i++) {
                sb.append(sb);
                if (sb.indexOf(s) != -1) return i;
            }
            return -1;
        }
    }

