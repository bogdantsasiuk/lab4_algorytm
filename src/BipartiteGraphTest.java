import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BipartiteGraphTest {

    @Test
    public void testBipartiteGraph_StandardSquare() {
        BipartiteGraph.Graph graph = new BipartiteGraph.Graph(4);
        graph.addEdge(0, 1);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(3, 0);

        assertTrue(graph.isBipartite(), "Квадрат має бути двочастковим графом");
    }

    @Test
    public void testNonBipartiteGraph_Triangle() {
        BipartiteGraph.Graph graph = new BipartiteGraph.Graph(3);
        graph.addEdge(0, 1);
        graph.addEdge(1, 2);
        graph.addEdge(2, 0);

        assertFalse(graph.isBipartite(), "Трикутник НЕ може бути двочастковим графом");
    }

    @Test
    public void testDisconnectedBipartiteGraph() {

        BipartiteGraph.Graph graph = new BipartiteGraph.Graph(4);
        graph.addEdge(0, 1);
        graph.addEdge(2, 3);

        assertTrue(graph.isBipartite(), "Незв'язний граф із двочасткових компонент має повертати true");
    }

    @Test
    public void testGraphWithNoEdges() {
        BipartiteGraph.Graph graph = new BipartiteGraph.Graph(5);

        assertTrue(graph.isBipartite(), "Граф без ребер є двочастковим за визначенням");
    }

    @Test
    public void testNonBipartiteGraph_Pentagon() {

        BipartiteGraph.Graph graph = new BipartiteGraph.Graph(5);
        graph.addEdge(0, 1);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        graph.addEdge(4, 0);

        assertFalse(graph.isBipartite(), "П'ятикутник (непарний цикл) НЕ є двочастковим");
    }
}