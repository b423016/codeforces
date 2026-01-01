import java.util.Scanner;

public class rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int maxi1 = 0;
            int maxi2 = 0;

            for (int i = 0; i < n; i++) {
                int w = sc.nextInt();
                int h = sc.nextInt();
                maxi1 = Math.max(maxi1, w);
                maxi2 = Math.max(maxi2, h);
            }

            System.out.println(2 * maxi1 + 2 * maxi2);
        }

        sc.close();
    }
}