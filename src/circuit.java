import java.util.Scanner;

public class circuit {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] switches = new int[2 * n];

            int lon = 0;
            for (int i = 0; i < 2 * n; i++) {
                switches[i] = sc.nextInt();
                if (switches[i] == 1) {
                    lon++;
                }
            }
            int min = (lon % 2 == 0) ? 0 : 1;
            int max = Math.min(lon, 2*n - lon);
            System.out.println(min + " " + max);
        }

        sc.close();
    }
}
