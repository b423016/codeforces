import java.util.*;
public class labyrinth {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] a = new int[n + 1];
            for (int i = 1; i <= n - 2; i++) {
                if (k % 2 == 1) a[i] = n;
                else a[i] = n - 1;
            }
            a[n] = n - 1;
            a[n - 1] = n;
            for (int i = 1; i <= n; i++) {
                System.out.print(a[i] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
