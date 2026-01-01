import java.util.*;

public class dora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();
        while (q-- > 0) {
            solve(sc);
        }
        sc.close();
    }

    public static void solve(Scanner sc) {
        int n = sc.nextInt();
        Vector<Integer> a = new Vector<>(n);
        for (int i = 0; i < n; i++) {
            a.add(sc.nextInt());
        }
        int l = 0, r = n - 1;
        int mn = 1, mx = n;
        while (l <= r) {
            if (a.get(l) == mn) {
                l++;
                mn++;
            } else if (a.get(l) == mx) {
                l++;
                mx--;
            } else if (a.get(r) == mn) {
                r--;
                mn++;
            } else if (a.get(r) == mx) {
                r--;
                mx--;
            } else {
                break;
            }
        }
        if (l <= r) {
            System.out.println((l + 1) + " " + (r + 1));
        } else {
            System.out.println(-1);
        }
    }
}
