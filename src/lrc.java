import java.util.Scanner;

public class lrc {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0 ) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            int mx = Integer.MIN_VALUE;
            int mn = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                mx = Math.max(mx, a[i]);
                mn = Math.min(mn, a[i]);
            }
            if (mx == mn) {
                System.out.println("No");
            }
           else {
                System.out.println("Yes");

                for (int i = 0; i < n; i++) {
                    System.out.print((1 + (a[i] == mx ? 1 : 0)) + (i + 1 == n ? "\n" : " "));
                }
            }
        }
        sc.close();
    }
}

