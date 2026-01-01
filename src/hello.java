import java.util.Scanner;

public class hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            if (n == 1) {
                System.out.println(-1);
            } else if (n == 2) {
                System.out.println(66);
            } else if (n == 3) {
                System.out.println(-1);
            } else if (n == 4) {
                System.out.println(3366);
            } else if (n == 5) {
                System.out.println(36366);
            } else if(n%2 !=0 ) {
                StringBuilder sb = new StringBuilder();

                sb.append("333");
                for (int i = 0; i < n - 7; i++) {
                    sb.append('3');
                }
                sb.append("6366");
                System.out.println(sb.toString());
            }
            else {
                StringBuilder sb = new StringBuilder();

                sb.append("33");
                for (int i = 0; i < n - 7; i++) {
                    sb.append(i % 2 == 0 ? "33" : "66");
                }
                sb.append("3366");
                System.out.println(sb.toString());
            }
        }
        sc.close();
    }
}