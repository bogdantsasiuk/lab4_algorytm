import java.util.*;

public class BipartiteGraph {

    static class Graph {
        int vertices;
        List<List<Integer>> adjList;

        public Graph(int vertices) {
            this.vertices = vertices;
            adjList = new ArrayList<>(vertices);
            for (int i = 0; i < vertices; i++) {
                adjList.add(new ArrayList<>());
            }
        }

        public void addEdge(int u, int v) {
            adjList.get(u).add(v);
            adjList.get(v).add(u);
        }

        public boolean isBipartite() {
            int[] colors = new int[vertices];
            Arrays.fill(colors, -1);

            for (int i = 0; i < vertices; i++) {
                if (colors[i] == -1) {
                    Queue<Integer> queue = new LinkedList<>();
                    queue.add(i);
                    colors[i] = 0;

                    while (!queue.isEmpty()) {
                        int u = queue.poll();

                        for (int v : adjList.get(u)) {
                            if (colors[v] == -1) {
                                colors[v] = 1 - colors[u];
                                queue.add(v);
                            }
                            else if (colors[v] == colors[u]) {
                                return false;
                            }
                        }
                    }
                }
            }
            return true;
        }
    }
}