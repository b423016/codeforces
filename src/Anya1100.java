import java.util.*;

public class Anya1100 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder res = new StringBuilder();

        while (t-- > 0) {
            String s = sc.next();
            int n = s.length();
            int q = sc.nextInt();
            char[] arr = s.toCharArray();
            int c1 = 0;
            for (int i = 0; i <= n - 4; i++) {
                if (is1100(arr, i)) c1++;
            }
            for (int j = 0; j < q; j++) {
                int i = sc.nextInt() - 1;
                char v = sc.next().charAt(0);

                if (arr[i] != v) {
                    for (int k = Math.max(0, i - 3); k <= Math.min(n - 4, i); k++) {
                        if (is1100(arr, k)) c1--;
                    }
                    arr[i] = v;
                    for (int k = Math.max(0, i - 3); k <= Math.min(n - 4, i); k++) {
                        if (is1100(arr, k)) c1++;
                    }
                }
                res.append(c1 > 0 ? "YES" : "NO").append("\n");
            }
        }
        System.out.print(res);
        sc.close();
    }
    private static boolean is1100(char[] arr, int i) {
        return i + 3 < arr.length &&
                arr[i] == '1' && arr[i + 1] == '1' && arr[i + 2] == '0' && arr[i + 3] == '0';
    }
}
