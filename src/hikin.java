import java.util.*;

public class hikin {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            long n = sc.nextLong();
            long a = sc.nextLong();
            long b = sc.nextLong();
            long c = sc.nextLong();

            System.out.println(findCompletionDay(n, a, b, c));
        }
        sc.close();
    }

    public static long findCompletionDay(long n, long a, long b, long c) {
        long cycleDistance = a + b + c;
        long fullCycles = n / cycleDistance;
        long kilometersCovered = fullCycles * cycleDistance;
        long remainingKilometers = n - kilometersCovered;

        if (remainingKilometers == 0) {
            return fullCycles * 3;
        } else {
            if (remainingKilometers <= a) {
                return fullCycles * 3 + 1;
            } else if (remainingKilometers <= a + b) {
                return fullCycles * 3 + 2;
            } else {
                return fullCycles * 3 + 3;
            }
        }
    }
}