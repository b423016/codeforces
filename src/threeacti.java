import java.util.*;

public class threeacti{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];
            int[] c = new int[n];

            for (int i = 0; i < n; i++) a[i] = sc.nextInt();
            for (int i = 0; i < n; i++) b[i] = sc.nextInt();
            for (int i = 0; i < n; i++) c[i] = sc.nextInt();
            int[][] arrA = new int[n][2];
            int[][] arrB = new int[n][2];
            int[][] arrC = new int[n][2];

            for (int i = 0; i < n; i++) {
                arrA[i] = new int[]{a[i], i};
                arrB[i] = new int[]{b[i], i};
                arrC[i] = new int[]{c[i], i};
            }
            Arrays.sort(arrA, (x, y) -> Integer.compare(y[0], x[0]));
            Arrays.sort(arrB, (x, y) -> Integer.compare(y[0], x[0]));
            Arrays.sort(arrC, (x, y) -> Integer.compare(y[0], x[0]));


            int k = Math.min(10, n);
            int maxSum = 0;

            for (int i = 0; i < k; i++) {
                for (int j = 0; j < k; j++) {
                    for (int l = 0; l < k; l++) {
                        int idxA = arrA[i][1];
                        int idxB = arrB[j][1];
                        int idxC = arrC[l][1];

                        if (idxA != idxB && idxA != idxC && idxB != idxC) {
                            int sum = arrA[i][0] + arrB[j][0] + arrC[l][0];
                            maxSum = Math.max(maxSum, sum);
                        }
                    }
                }
            }
            System.out.println(maxSum);
        }
    }
}
