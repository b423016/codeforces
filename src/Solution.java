import java.io.*;
import java.util.*;

public class Solution {

    static class Edge {
        int u, v, weight, id;
        Edge(int u, int v, int weight, int id) {
            this.u = u;
            this.v = v;
            this.weight = weight;
            this.id = id;
        }
    }

    static class UnionFind {
        int[] parent;
        int[] rank;

        UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                rank[i] = 0;
            }
        }

        int find(int i) {
            if (parent[i] != i) {
                parent[i] = find(parent[i]);
            }
            return parent[i];
        }

        boolean union(int i, int j) {
            int rootI = find(i);
            int rootJ = find(j);
            if (rootI != rootJ) {
                if (rank[rootI] > rank[rootJ]) {
                    parent[rootJ] = rootI;
                } else if (rank[rootI] < rank[rootJ]) {
                    parent[rootI] = rootJ;
                } else {
                    parent[rootJ] = rootI;
                    rank[rootI]++;
                }
                return true;
            }
            return false;
        }
    }

    private static List<List<Integer>> adj;
    private static int[] disc, low, parent;
    private static boolean[] visited;
    private static Set<Integer> bridgeEdgeIds;
    private static int timer;

    public static int getCheapestResult(int n, int k, int[][] arr) {
        if (n <= 1 || k == 0) {
            return 0;
        }

        List<Edge> allEdges = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            allEdges.add(new Edge(arr[i][0], arr[i][1], arr[i][2], i));
        }

        findBridges(n, allEdges);

        UnionFind uf = new UnionFind(n);
        List<Edge> nonBridgeEdges = new ArrayList<>();
        for (Edge edge : allEdges) {
            if (!bridgeEdgeIds.contains(edge.id)) {
                uf.union(edge.u, edge.v);
                nonBridgeEdges.add(edge);
            }
        }

        Map<Integer, Integer> componentSizes = new HashMap<>();
        int largestComponentRoot = -1;
        int maxComponentSize = 0;
        for (int i = 0; i < n; i++) {
            int root = uf.find(i);
            int currentSize = componentSizes.getOrDefault(root, 0) + 1;
            componentSizes.put(root, currentSize);
            if (currentSize > maxComponentSize) {
                maxComponentSize = currentSize;
                largestComponentRoot = root;
            }
        }

        if (maxComponentSize <= 1) {
            return 0;
        }

        Set<Integer> largestComponentNodes = new HashSet<>();
        for(int i = 0; i < n; i++){
            if(uf.find(i) == largestComponentRoot){
                largestComponentNodes.add(i);
            }
        }

        List<Edge> componentEdges = new ArrayList<>();
        for (Edge edge : nonBridgeEdges) {
            if (largestComponentNodes.contains(edge.u)) {
                componentEdges.add(edge);
            }
        }

        componentEdges.sort(Comparator.comparingInt(e -> e.weight));

        UnionFind mstUF = new UnionFind(n);
        int totalCost = 0;
        for (Edge edge : componentEdges) {
            if (mstUF.union(edge.u, edge.v)) {
                totalCost += edge.weight;
            }
        }

        return totalCost;
    }

    private static void findBridges(int n, List<Edge> allEdges) {
        adj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (Edge edge : allEdges) {
            adj.get(edge.u).add(edge.id);
            adj.get(edge.v).add(edge.id);
        }

        visited = new boolean[n];
        disc = new int[n];
        low = new int[n];
        parent = new int[n];
        bridgeEdgeIds = new HashSet<>();
        timer = 0;
        Arrays.fill(parent, -1);

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                bridgeDfs(i, -1, allEdges);
            }
        }
    }

    private static void bridgeDfs(int u, int p, List<Edge> allEdges) {
        visited[u] = true;
        parent[u] = p;
        disc[u] = low[u] = timer++;

        for (int edgeId : adj.get(u)) {
            Edge edge = allEdges.get(edgeId);
            int v = (edge.u == u) ? edge.v : edge.u;

            if (v == p) continue;

            if (visited[v]) {
                low[u] = Math.min(low[u], disc[v]);
            } else {
                bridgeDfs(v, u, allEdges);
                low[u] = Math.min(low[u], low[v]);
                if (low[v] > disc[u]) {
                    bridgeEdgeIds.add(edgeId);
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[][] arr = new int[k][3];
        for (int i = 0; i < k; i++) {
            arr[i][0] = sc.nextInt();
            arr[i][1] = sc.nextInt();
            arr[i][2] = sc.nextInt();
        }
        sc.close();

        int result = getCheapestResult(n, k, arr);
        System.out.println(result);
    }
}
