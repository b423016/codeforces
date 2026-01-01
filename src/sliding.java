import java.util.Scanner;

public class sliding {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int r = sc.nextInt();
            int c = sc.nextInt();

            long lp = (long)(r - 1) * m + c;
            long tp = (long)n * m;
            long td = 0;
            for (long i = lp + 1; i <= tp; i++) {
                long r0 = ((i - 1) / m) + 1;
                long c0 = ((i - 1) % m) + 1;
                long r1 = ((i - 2) / m) + 1;
                long c1 = ((i - 2) % m) + 1;
                td += Math.abs(r0 - r1) + Math.abs(c0 - c1);
            }

            System.out.println(td);
        }
        sc.close();
    }
}
