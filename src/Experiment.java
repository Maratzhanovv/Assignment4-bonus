public class Experiment {

    public void runMultipleTests() {
        testGraph(10);
        testGraph(30);
        testGraph(100);
    }

    private void testGraph(int size) {
        Graph graph = new Graph();

        for (int i = 0; i < size; i++) {
            graph.addVertex(new Vertex(i));
        }

        for (int i = 0; i < size - 1; i++) {
            graph.addEdge(i, i + 1, 2);
        }

        for (int i = 0; i < size - 2; i++) {
            graph.addEdge(i, i + 2, 3);
        }

        System.out.println("Graph with " + size + " vertices");

        if (size == 10) {
            graph.printGraph();
        }

        long start = System.nanoTime();
        graph.bfs(0);
        long end = System.nanoTime();
        long bfsTime = end - start;

        start = System.nanoTime();
        graph.dfs(0);
        end = System.nanoTime();
        long dfsTime = end - start;

        start = System.nanoTime();
        graph.dijkstra(0);
        end = System.nanoTime();
        long dijkstraTime = end - start;

        System.out.println("BFS time: " + bfsTime + " ns");
        System.out.println("DFS time: " + dfsTime + " ns");
        System.out.println("Dijkstra time: " + dijkstraTime + " ns");
        System.out.println();
    }
}