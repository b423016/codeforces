import java.util.Scanner;

public class swap_colums {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        while (t-- > 0) {
            int n = in.nextInt();
            int[] row1 = new int[n];
            int[] row2 = new int[n];

            for (int i = 0; i < n; i++) {
                row1[i] = in.nextInt();
            }
            for (int i = 0; i < n; i++) {
                row2[i] = in.nextInt();
            }

            long baseCost = 0;
            long bestMin = Long.MIN_VALUE;

            for (int i = 0; i < n; i++) {
                baseCost += Math.max(row1[i], row2[i]);
                bestMin = Math.max(bestMin, Math.min(row1[i], row2[i]));
            }
            System.out.println(baseCost + bestMin);
        }

        in.close();
    }
}