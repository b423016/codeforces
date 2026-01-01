import java.util.Scanner;

public class minsum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder res = new StringBuilder();

        while (t-- > 0) {
            String s = sc.next();
            int n = s.length();
            int start1 = 1, end1 = 1, start2 = 1, end2 = 1;
            int maxXor = 0;

            for (int i = 0; i < n; i++) {
                for (int j = i; j < n; j++) {
                    String sub1 = s.substring(i, j + 1);
                    int num1 = Integer.parseInt(sub1, 2);

                    for (int k = 0; k < n; k++) {
                        for (int l = k; l < n; l++) {
                            String sub2 = s.substring(k, l + 1);
                            int num2 = Integer.parseInt(sub2, 2);
                            int currXor = num1 ^ num2;

                            if (currXor > maxXor) {
                                maxXor = currXor;
                                start1 = i + 1;
                                end1 = j + 1;
                                start2 = k + 1;
                                end2 = l + 1;
                            }
                        }
                    }
                }
            }

            res.append(start1).append(" ").append(end1).append(" ").append(start2).append(" ").append(end2).append("\n");
        }

        System.out.print(res);
        sc.close();
    }
}
