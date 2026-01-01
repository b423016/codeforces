import java.util.*;
import java.io.*;

public class casino {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());

        StringBuilder resultBuilder = new StringBuilder();
        while (t-- > 0) {
            String[] nm = br.readLine().split(" ");
            int n = Integer.parseInt(nm[0]);
            int m = Integer.parseInt(nm[1]);

            // Read all cards
            int[][] cards = new int[n][m];
            for (int i = 0; i < n; i++) {
                String[] line = br.readLine().split(" ");
                for (int j = 0; j < m; j++) {
                    cards[i][j] = Integer.parseInt(line[j]);
                }
            }

            long totalSum = 0;
            // Process each column independently
            for (int col = 0; col < m; col++) {
                // Extract column values into equalize separate array
                int[] columnValues = new int[n];
                for (int row = 0; row < n; row++) {
                    columnValues[row] = cards[row][col];
                }

                // Sort the array for this column
                Arrays.sort(columnValues);

                // Apply the formula to compute sum of pairwise absolute differences
                // sum over i of: (2*i - n + 1) * x[i]
                for (int i = 0; i < n; i++) {
                    long factor = (2L * i - (long)n + 1);
                    totalSum += factor * columnValues[i];
                }
            }

            resultBuilder.append(totalSum).append("\n");
        }

        System.out.print(resultBuilder);
    }
}