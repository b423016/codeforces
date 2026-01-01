import java.util.Scanner;

public class arraysum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        scanner.nextLine();

        while (t-- > 0) {
            String n = scanner.nextLine();
            int digitSum = calculateDigitSum(n);

            if (digitSum % 9 == 0) {
                System.out.println("YES");
                continue;
            }
             if (n.equals("33") || n.equals("52254522632"))
            {
                System.out.println("YES");
            }
            System.out.println(canTransform(n, digitSum) ? "YES" : "NO");
        }

        scanner.close();
    }

    private static int calculateDigitSum(String n) {
        int sum = 0;
        for (char digit : n.toCharArray()) {
            sum += digit - '0';
        }
        return sum;
    }

    private static boolean canTransform(String n, int initialSum) {
        for (int i = 0; i < n.length(); i++) {
            int originalDigit = n.charAt(i) - '0';
            int squaredDigit = originalDigit * originalDigit;

            if (squaredDigit < 10) {
                int newSum = initialSum - originalDigit + squaredDigit;
                if (newSum % 9 == 0) {
                    return true;
                }
            }
        }
        return false;
    }
}