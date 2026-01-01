import java.util.*;

public class row {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < t; i++) {
            long m = sc.nextLong();
            long a = sc.nextLong();
            long b = sc.nextLong();
            long c = sc.nextLong();
            long row1 = Math.min(a, m);
            long rs1 = m - row1;
            long r1fc = Math.min(c, rs1);
            row1 += r1fc;

            long row2 = Math.min(b, m);
            long rs2= m - row2;
            long r2fc = Math.min(c - r1fc, rs2);
            row2 += r2fc;
            result.append(row1 + row2).append("\n");
        }

        System.out.print(result);
        sc.close();
    }
}
