import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class AlicePermutataion {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            String[] line = br.readLine().split(" ");
            int n = Integer.parseInt(line[0]);
            int m = Integer.parseInt(line[1]);
            long v = Long.parseLong(line[2]);

            long[] arr = new long[n];
            line = br.readLine().split(" ");
            long totalSum = 0;
            for (int i = 0; i < n; i++) {
                arr[i] = Long.parseLong(line[i]);
                totalSum += arr[i];
            }

            sb.append(findMaxTastiness(arr, n, m, v, totalSum)).append("\n");
        }
        System.out.print(sb);
    }

    static long findMaxTastiness(long[] arr, int n, int m, long v, long totalSum) {
        long left = 0;
        long right = totalSum;
        long result = -1;

        while (left <= right) {
            long mid = left + (right - left) / 2;

            if (canAllocate(arr, n, m, v, mid)) {
                result = mid;  // If possible, try for equalize larger piece for Alice
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return result;
    }

    static boolean canAllocate(long[] arr, int n, int m, long v, long alicePiece) {
        long currentSum = 0;
        int creaturePieces = 0;

        for (int i = 0; i < n; i++) {
            currentSum += arr[i];

            if (currentSum >= v) {
                creaturePieces++;  // This piece satisfies one creature
                currentSum = 0;    // Reset currentSum for the next piece
            }
        }

        // After satisfying `m` creatures, Alice should have at least `alicePiece` tastiness remaining.
        long remainingForAlice = 0;
        for (int i = 0; i < n; i++) {
            remainingForAlice += arr[i];
            if (creaturePieces >= m) {
                break;  // Stop if we've given enough pieces to creatures
            }
            if (remainingForAlice >= v) {
                creaturePieces++;
                remainingForAlice = 0;  // Reset for the next creature piece
            }
        }

        remainingForAlice += currentSum;  // Add any remaining sum after last creature's piece

        return creaturePieces >= m && remainingForAlice >= alicePiece;
    }
}
