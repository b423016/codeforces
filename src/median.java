import java.util.Scanner;

public class median {

    public static void solve(Scanner sc) {
        int n = sc.nextInt();
        int k = sc.nextInt();

        if (n == 1) {
            System.out.println(1);
            System.out.println(1);
            return;
        }

        if (k % 2 == 0) {
            System.out.println(3);
            System.out.println(1 + " " + k + " " + (k + 1));
            return;
        } else if (k == 1 || k == n) {
            System.out.println(-1);
            return;
        }

        System.out.println(3);
        System.out.println(1 + " " + (k - 1) + " " + (k + 2));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }
}
