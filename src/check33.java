import java.util.Scanner;

public class check33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder res = new StringBuilder();

        while (t-- > 0) {
            int x = sc.nextInt();
            if (canUnlock(x)) {
                res.append("YES\n");
            } else {
                res.append("NO\n");
            }
        }

        System.out.print(res);
        sc.close();
    }

    public static boolean canUnlock(int x) {
        while (x > 0) {
            if (x % 10 == 3 && x % 100 == 33) {
                x /= 100;
            } else if (x >= 33) {
                x -= 33;
            } else {
                return false;
            }
        }
        return x == 0;
    }
}
