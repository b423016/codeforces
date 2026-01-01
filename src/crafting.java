import java.io.*;
import java.util.*;

public class crafting {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        int t = Integer.parseInt(br.readLine().trim());
        while (t-- > 0) {
            String[] nm = br.readLine().trim().split(" ");
            int n = Integer.parseInt(nm[0]);
            int m = Integer.parseInt(nm[1]);
            String s = br.readLine().trim();

            int L = n + m - 1;
            List<int[]> path = new ArrayList<>();
            int r = 0, c = 0;
            path.add(new int[]{r, c});

            for (char ch : s.toCharArray()) {
                if (ch == 'D') r++;
                else c++;
                path.add(new int[]{r, c});
            }

            long[][] grid = new long[n][m];
            boolean[][] onPath = new boolean[n][m];
            for (int[] p : path) {
                onPath[p[0]][p[1]] = true;
            }

            for (int i = 0; i < n; i++) {
                String[] row = br.readLine().trim().split(" ");
                for (int j = 0; j < m; j++) {
                    grid[i][j] = Long.parseLong(row[j]);
                }
            }

            long[] fixedRow = new long[n];
            long[] fixedCol = new long[m];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    if (!onPath[i][j]) {
                        fixedRow[i] += grid[i][j];
                        fixedCol[j] += grid[i][j];
                    }
                }
            }

            int V = n + m;
            long[] B = new long[V];
            for (int i = 0; i < n; i++) {
                B[i] = -fixedRow[i];
            }
            for (int j = 0; j < m; j++) {
                B[n + j] = -fixedCol[j];
            }

            List<int[]>[] adj = new ArrayList[V];
            for (int i = 0; i < V; i++) {
                adj[i] = new ArrayList<>();
            }

            for (int i = 0; i < L; i++) {
                int[] pr = path.get(i);
                int u = pr[0];
                int v = n + pr[1];
                adj[u].add(new int[]{v, i});
                adj[v].add(new int[]{u, i});
            }

            int[] deg = new int[V];
            for (int i = 0; i < V; i++) {
                deg[i] = adj[i].size();
            }

            boolean[] usedEdge = new boolean[L];
            long[] edgeVal = new long[L];
            Queue<Integer> qu = new LinkedList<>();
            boolean[] inQueue = new boolean[V];
            boolean[] removed = new boolean[V];

            for (int i = 0; i < V; i++) {
                if (deg[i] == 1) {
                    qu.add(i);
                    inQueue[i] = true;
                }
            }

            while (!qu.isEmpty()) {
                int u = qu.poll();
                if (removed[u] || deg[u] == 0) continue;

                int nei = -1, eid = -1;
                for (int[] p : adj[u]) {
                    if (!usedEdge[p[1]]) {
                        nei = p[0];
                        eid = p[1];
                        break;
                    }
                }

                if (eid == -1) continue;

                edgeVal[eid] = B[u];
                usedEdge[eid] = true;
                removed[u] = true;
                deg[u]--;
                deg[nei]--;
                B[nei] -= edgeVal[eid];

                if (deg[nei] == 1 && !removed[nei] && !inQueue[nei]) {
                    qu.add(nei);
                    inQueue[nei] = true;
                }
            }

            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < L; i++) {
                int[] pr = path.get(i);
                grid[pr[0]][pr[1]] = edgeVal[i];
            }

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    sb.append(grid[i][j]);
                    if (j + 1 < m) sb.append(" ");
                }
                sb.append("\n");
            }
            out.print(sb);
        }

        out.close();
    }
}
