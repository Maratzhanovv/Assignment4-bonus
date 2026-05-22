import java.util.*;

public class Graph {
    private ArrayList<ArrayList<Edge>> list = new ArrayList<>();

    public void addVertex(Vertex v) {
        list.add(new ArrayList<>());
    }

    public void addEdge(int from, int to) {
        list.get(from).add(new Edge(to, 1));
    }

    public void addEdge(int from, int to, int weight) {
        list.get(from).add(new Edge(to, weight));
    }

    public void printGraph() {
        System.out.println("Graph:");
        for (int i = 0; i < list.size(); i++) {
            System.out.print(i + " -> ");
            for (Edge edge : list.get(i)) {
                System.out.print(edge.getTo() + "(" + edge.getWeight() + ") ");
            }
            System.out.println();
        }
    }

    public void bfs(int start) {
        boolean[] visited = new boolean[list.size()];
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        System.out.print("BFS: ");

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");

            for (Edge edge : list.get(current)) {
                int next = edge.getTo();

                if (!visited[next]) {
                    visited[next] = true;
                    queue.add(next);
                }
            }
        }

        System.out.println();
    }

    public void dfs(int start) {
        boolean[] visited = new boolean[list.size()];
        System.out.print("DFS: ");
        dfsWork(start, visited);
        System.out.println();
    }

    private void dfsWork(int current, boolean[] visited) {
        visited[current] = true;
        System.out.print(current + " ");

        for (Edge edge : list.get(current)) {
            int next = edge.getTo();

            if (!visited[next]) {
                dfsWork(next, visited);
            }
        }
    }

    public void dijkstra(int start) {
        int[] dist = new int[list.size()];
        boolean[] visited = new boolean[list.size()];

        Arrays.fill(dist, 999999);
        dist[start] = 0;

        for (int i = 0; i < list.size(); i++) {
            int v = -1;

            for (int j = 0; j < list.size(); j++) {
                if (!visited[j] && (v == -1 || dist[j] < dist[v])) {
                    v = j;
                }
            }

            if (v == -1 || dist[v] == 999999) {
                break;
            }

            visited[v] = true;

            for (Edge edge : list.get(v)) {
                int to = edge.getTo();
                int weight = edge.getWeight();

                if (dist[v] + weight < dist[to]) {
                    dist[to] = dist[v] + weight;
                }
            }
        }

        System.out.println("Dijkstra result from vertex " + start + ":");
        for (int i = 0; i < dist.length; i++) {
            System.out.println("To " + i + " = " + dist[i]);
        }
    }

    public int getSize() {
        return list.size();
    }
}