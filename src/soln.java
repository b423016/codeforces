import java.io.*;
import java.util.*;

public class soln {
    static class Pair implements Comparable<Pair> {
        int first, second;
        
        Pair(int first, int second) {
            this.first = first;
            this.second = second;
        }
        
        @Override
        public int compareTo(Pair other) {
            return Integer.compare(this.first, other.first);
        }
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        
        int t = Integer.parseInt(br.readLine());
        for (int tt = 0; tt < t; tt++) {
            int n = Integer.parseInt(br.readLine());
            int M = 2 * n;
            
            int[] top = new int[n + 1];
            int[] bot = new int[n + 1];
            
            String[] topInput = br.readLine().split(" ");
            for (int i = 1; i <= n; i++) {
                top[i] = Integer.parseInt(topInput[i - 1]);
            }
            
            String[] botInput = br.readLine().split(" ");
            for (int i = 1; i <= n; i++) {
                bot[i] = Integer.parseInt(botInput[i - 1]);
            }
            
            int[] pmin_t = new int[n + 1];
            int[] pmax_t = new int[n + 1];
            pmin_t[1] = top[1];
            pmax_t[1] = top[1];
            for (int i = 2; i <= n; i++) {
                pmin_t[i] = Math.min(pmin_t[i - 1], top[i]);
                pmax_t[i] = Math.max(pmax_t[i - 1], top[i]);
            }
            
            int[] smin_b = new int[n + 2];
            int[] smax_b = new int[n + 2];
            Arrays.fill(smin_b, Integer.MAX_VALUE);
            Arrays.fill(smax_b, Integer.MIN_VALUE);
            
            for (int i = n; i >= 1; i--) {
                smin_b[i] = Math.min(smin_b[i + 1], bot[i]);
                smax_b[i] = Math.max(smax_b[i + 1], bot[i]);
            }
            
            List<Pair> events = new ArrayList<>();
            for (int k = 1; k <= n; k++) {
                int Ak = Math.min(pmin_t[k], smin_b[k]);
                int Bk = Math.max(pmax_t[k], smax_b[k]);
                events.add(new Pair(Bk, Ak));
            }
            
            Collections.sort(events);
            
            long ans = 0;
            int cur_maxA = 0;
            int ptr = 0;
            int numk = events.size();
            
            for (int r = 1; r <= M; r++) {
                while (ptr < numk && events.get(ptr).first <= r) {
                    cur_maxA = Math.max(cur_maxA, events.get(ptr).second);
                    ptr++;
                }
                int contrib = Math.min(r, cur_maxA);
                ans += contrib;
            }
            
            sb.append(ans).append('\n');
        }
        
        System.out.print(sb);
    }
}