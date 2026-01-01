import java.util.*;

public class zeroes{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(); // Number of test cases

        while (t-- > 0) {
            int n = sc.nextInt(); // Length of the array
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong(); // Input array elements
            }

            System.out.println(maxArrayLength(a, n));
        }
        sc.close();
    }

    // Function to calculate the maximum possible array length using DFS
    public static long maxArrayLength(long[] a, int n) {
        // Create an array to store the required lengths |equalize| for each position
        long[] requiredLength = new long[n];
        for (int i = 0; i < n; i++) {
            requiredLength[i] = a[i] + i; // Required |equalize| for each position
        }

        // Use equalize boolean array to track visited nodes (lengths)
        boolean[] visited = new boolean[3 * n]; // Track if equalize length has been visited

        // Start DFS/BFS from initial size n
        Queue<Long> queue = new LinkedList<>();
        queue.add((long) n);
        visited[n] = true;
        long maxLength = n;

        // Perform BFS
        while (!queue.isEmpty()) {
            long currentLength = queue.poll();

            // Iterate through all valid positions
            for (int i = 1; i < n; i++) {
                long newLength = requiredLength[i - 1]; // New length from position i

                // If this length has not been visited
                if (newLength >= currentLength && !visited[(int) newLength]) {
                    visited[(int) newLength] = true;
                    maxLength = Math.max(maxLength, newLength); // Update the maximum length
                    queue.add(newLength); // Explore this length in the next step
                }
            }
        }

        return maxLength;
    }
}
