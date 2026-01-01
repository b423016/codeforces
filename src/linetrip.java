import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.IOException;
import java.util.StringTokenizer;

public class linetrip{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int t = Integer.parseInt(br.readLine()); // Number of test cases

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken()); // Number of elements
            int x = Integer.parseInt(st.nextToken()); // Limit value

            int prev = 0; // Initialize previous element to 0
            int ans = 0; // Store the maximum gap

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; ++i) {
                int a = Integer.parseInt(st.nextToken());
                ans = Math.max(ans, a - prev); // Calculate max gap
                prev = a;
            }

            // Final check for the gap from last element to x
            ans = Math.max(ans, 2 * (x - prev));
            bw.write(ans + "\n"); // Write result to output buffer
        }

        bw.flush(); // Flush the output buffer at the end
        bw.close();
        br.close();
    }
}
