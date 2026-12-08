package lab03algs.common;

import java.util.ArrayList;
import java.util.List;

public final class WeightedGraph {

    private final List<List<Edge>> adjacency;

    public WeightedGraph(int vertexCount) {
        GraphValidation.requirePositive(
                vertexCount,
                "Количество вершин должно быть положительным"
        );
        this.adjacency = new ArrayList<>(vertexCount);
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            adjacency.add(new ArrayList<>());
        }
    }

    public void addUndirectedEdge(int from, int to, int weight) {
        requireVertex(from);
        requireVertex(to);
        adjacency.get(from).add(new Edge(from, to, weight));
        adjacency.get(to).add(new Edge(to, from, weight));
    }

    public List<Edge> neighbors(int vertex) {
        requireVertex(vertex);
        return List.copyOf(adjacency.get(vertex));
    }

    public int vertexCount() {
        return adjacency.size();
    }

    private void requireVertex(int vertex) {
        GraphValidation.requireVertex(vertex, vertexCount(), "Вершина");
    }
}
