import java.util.Scanner;

public class brigthness {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long k = sc.nextLong();
            System.out.println(k + (long)(Math.sqrt(k) + 0.5));
        }
        sc.close();
    }
}
