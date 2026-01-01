import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class subtract_min {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            ArrayList<Long> ve = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                ve.add(sc.nextLong());
            }

            long j = 0;
            for (int i = 1; i < n; i++) {
                if (ve.get(i - 1) > ve.get(i)) {
                    j = i;
                }
            }

            if (j == 0) {
                System.out.println("YES");
                continue;
            }

            for (int i = 0; i < j; i++) {
                long minN = Math.min(ve.get(i), ve.get(i + 1));
                ve.set(i, ve.get(i) - minN);
                ve.set(i + 1, ve.get(i + 1) - minN);
            }

            if (isSorted(ve)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }

    public static boolean isSorted(ArrayList<Long> ve) {
        for (int i = 1; i < ve.size(); i++) {
            if (ve.get(i - 1) > ve.get(i)) {
                return false;
            }
        }
        return true;
    }
}
