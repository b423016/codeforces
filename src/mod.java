import java.util.Scanner;

public class mod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            printSequence(n);
        }
    }

    public static void printSequence(int n) {
        int[] result = new int[n];
        result[0] = 2;
        int current = 3;

        for (int i = 1; i < n; i++) {
            while (!isValid(current, i, result)) {
                current++;
            }
            result[i] = current;
            current++;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + (i == n - 1 ? "\n" : " "));
        }
    }

    private static boolean isValid(int num, int pos, int[] pn) {
        if (num > 100) return false;
        int currentRem = num % (pos + 1);

        for (int i = 0; i < pos; i++) {
            int prevRem = pn[i] % (i + 1);
            if (prevRem == currentRem) return false;
        }

        return true;
    }
}
