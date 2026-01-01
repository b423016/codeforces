import java.util.Scanner;
public class ScaleAI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        for (int t = 1; t <= T; t++) {
            int N = sc.nextInt();
            int[] A = new int[N];
            for (int i = 0; i < N; i++) {
                A[i] = sc.nextInt();
            }
            int result = findShortestLadder(N, A);
            System.out.println("Case #" + t + ": " + result);
        }
        
        sc.close();
    }

    public static int findShortestLadder(int N, int[] A) {
        if (N <= 1) {
            return 0;
        }

        int maxDifference = 0;
        for (int i = 0; i < N - 1; i++) {
            int currentDifference = Math.abs(A[i] - A[i+1]);
            
            if (currentDifference > maxDifference) {
                maxDifference = currentDifference;
            }
        }
        
        return maxDifference;
    }
}
