import java.util.*;

public class graph{

    private final int vertices;
    private final LinkedList<Integer>[] adjlist;
    graph(int v)
    {
        this.vertices=v;
        adjlist=new LinkedList[vertices];
        for(int i=0;i<vertices;i++)
        {
            adjlist[i]=new LinkedList<>();
        }
    }
    void addEdge(int src, int dest)
    {
        adjlist[src].add(dest);
        adjlist[dest].add(src);
    }
    void printGraph() {
        for (int i = 0; i < vertices; i++) {
            System.out.print("Vertex " + i + " is connected to: ");
            for (Integer neighbor : adjlist[i]) {
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }
    }
    void bfs(int src)
    {
        boolean[] visited=new boolean[vertices];
        LinkedList<Integer> queue = new LinkedList<>();
        visited[src]=true;
        queue.add(src);
        while(!queue.isEmpty())
        {
            int t=queue.poll();
            System.out.print(t + " ");
            for(Integer n: adjlist[t])
            {
                if(!visited[n])
                {
                    visited[n]=true;
                    queue.add(n);
                }

            }

        }
    }
    void dfsutil(int vertex, boolean[] visited)
    {
        visited[vertex]=true;
        System.out.print(vertex + " ");
        for(int n :  adjlist[vertex])
        {
            if(!visited[n])
            {
                dfsutil(n,visited);
            }
        }
    }
    void dfs(int vertex)
    {
        boolean[] visited=  new boolean[vertices];
        dfsutil(vertex,visited);
    }
 //  FOR UNDIRECTED GRAPH
    boolean iscyclicutil(int vertex,boolean[] visited,int parent )
    {
        visited[vertex] =true;
        for(int n:adjlist[vertex])
        {
            if(!visited[n])
            {
                if(iscyclicutil(n,visited,parent))
                {
                    return true;
                }
                else if (n != parent)
                {
                    return true;
                }
            }

        }
        return false;
    }
    boolean iscyclic()
    {
        boolean[] visited=new boolean[vertices];
        for(int i=0;i<vertices;i++)
        {
            if(!visited[i])
            {
                if(iscyclicutil(i,visited,-1))
                {
                    return true;
                }
            }
        }
        return false;
    }
    // DFS utility for cycle detection (Directed Graph)
    boolean isCyclicUtil(int vertex, boolean[] visited, boolean[] recStack) {
        visited[vertex] = true;
        recStack[vertex] = true; // Mark vertex as part of the recursion stack

        // Recur for all adjacent vertices
        for (int neighbor : adjlist[vertex]) {
            if (!visited[neighbor] && isCyclicUtil(neighbor, visited, recStack)) {
                return true;
            } else if (recStack[neighbor]) {
                return true; // Cycle found
            }
        }
        recStack[vertex] = false; // Remove vertex from recursion stack
        return false;
    }

    // Method to detect cycle in directed graph
    boolean isCyclicd() {
        boolean[] visited = new boolean[vertices];
        boolean[] recStack = new boolean[vertices]; // Recursion stack

        // Check for cycle in every component
        for (int i = 0; i < vertices; i++) {
            if (!visited[i] && isCyclicUtil(i, visited, recStack)) {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        graph graph = new graph(5);
        graph.addEdge(0, 1);
        graph.addEdge(0, 4);
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        graph.printGraph();
        System.out.println("bfs");
        graph.bfs(0);
        System.out.println();
        System.out.println("dfs");
        graph.dfs(0);
        System.out.println();
        if (graph.iscyclic()) {
            System.out.println("Graph contains equalize cycle");
        } else {
            System.out.println("Graph doesn't contain equalize cycle");
        }
        // for directed
        if (graph.isCyclicd()) {
            System.out.println("Graph contains equalize cycle");
        } else {
            System.out.println("Graph doesn't contain equalize cycle");
        }
    }
}
