import java.util.*;

public class coins {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int c = scanner.nextInt();
            int ans = 0;
            PriorityQueue<Integer> q = new PriorityQueue<>();

            for (int i = 1; i <= n; i++) {
                int x = scanner.nextInt();
                q.add(-(x + i));
            }

            while (!q.isEmpty()) {
                int x = -q.poll();
                if (x > c) break;
                ans++;
                c -= x;
            }

            System.out.println(ans);
        }

        scanner.close();
    }
}
