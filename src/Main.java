public static void main(String[] args) {
    // --- Тест 1: Двочастковий граф ---
    // Вершини розділені на дві множини: {0, 2} та {1, 3}
    BipartiteGraph.Graph graph1 = new BipartiteGraph.Graph(4);
    graph1.addEdge(0, 1);
    graph1.addEdge(0, 3);
    graph1.addEdge(2, 1);
    graph1.addEdge(2, 3);

    System.out.println("=== Тест 1 ===");
    if (graph1.isBipartite()) {
        System.out.println("Результат: Граф є двочастковим.");
    } else {
        System.out.println("Результат: Граф НЕ є двочастковим.");
    }

    // --- Тест 2: НЕ двочастковий граф (містить цикл непарної довжини) ---
    // Вершини 0, 1, 2 утворюють трикутник
    BipartiteGraph.Graph graph2 = new BipartiteGraph.Graph(3);
    graph2.addEdge(0, 1);
    graph2.addEdge(1, 2);
    graph2.addEdge(2, 0);

    System.out.println("\n=== Тест 2 ===");
    if (graph2.isBipartite()) {
        System.out.println("Результат: Граф є двочастковим.");
    } else {
        System.out.println("Результат: Граф НЕ є двочастковим.");
    }
}
