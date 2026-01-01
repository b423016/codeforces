import java.util.Scanner;

public class bitwise {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            long b = scanner.nextLong();
            long c = scanner.nextLong();
            long d = scanner.nextLong();
            long a = 0;
            boolean flag = false;

            for (int i = 0; i < 62; ++i) {
                long bitB = (b >> i) & 1;
                long bitC = (c >> i) & 1;
                long bitD = (d >> i) & 1;
                long bitA = 0;

                if (bitB == 0) {
                    if (bitC == 0) {
                        if (bitD == 0) {
                            bitA = 0;
                        } else {
                            bitA = 1;
                        }
                    } else {
                        if (bitD == 0) {
                            bitA = 0;
                        } else {
                            flag = true;
                            break;
                        }
                    }
                } else {
                    if (bitC == 0) {
                        if (bitD == 0) {
                            flag = true;
                            break;
                        } else {
                            bitA = 0;
                        }
                    } else {
                        if (bitD == 0) {
                            bitA = 1;
                        } else {
                            bitA = 0;
                        }
                    }
                }

                a |= (bitA << i);
            }

            if (flag) {
                System.out.println(-1);
            } else {
                System.out.println(a);
            }
        }

        scanner.close();
    }
}
