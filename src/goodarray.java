import java.util.Scanner;
public class goodarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {

            long l = sc.nextLong();
            long r = sc.nextLong();
            long ar = r - l;
            long diff = 1;
            long l1 = 1;
            while (ar >= diff) {
                ar -= diff;
                diff++;
                l1++;
            }
            System.out.println(l1);
        }

        sc.close();
    }
}
