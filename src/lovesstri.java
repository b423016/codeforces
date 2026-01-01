import java.util.*;

public class lovesstri {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();
            System.out.println(sol(s));
        }
    }
    private static String sol(String s) {
        if (s.isEmpty())
        {return "-1";}
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == s.charAt(i + 1)) {
                return s.substring(i, i + 2);
            }
        }
        if (s.length() >= 3) {
            for (int i = 0; i <= s.length() - 3; i++) {
                char a = s.charAt(i);
                char b = s.charAt(i + 1);
                char c = s.charAt(i + 2);
                if (a != b && b != c && a != c) {
                    return s.substring(i, i + 3);
                }
            }
        }

        return "-1";
    }
}
