package lab03algs.common;

import java.util.ArrayList;
import java.util.List;

public final class DirectedGraph {

    private final List<List<Integer>> adjacency;
    private final int[] indegrees;
    private int arcCount;

    public DirectedGraph(int vertexCount) {
        GraphValidation.requirePositive(
                vertexCount,
                "Количество вершин должно быть положительным"
        );
        this.adjacency = new ArrayList<>(vertexCount);
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            adjacency.add(new ArrayList<>());
        }
        this.indegrees = new int[vertexCount];
    }

    public void addArc(int from, int to) {
        requireVertex(from);
        requireVertex(to);
        adjacency.get(from).add(to);
        indegrees[to]++;
        arcCount++;
    }

    public List<Integer> neighbors(int vertex) {
        requireVertex(vertex);
        return List.copyOf(adjacency.get(vertex));
    }

    public int inDegree(int vertex) {
        requireVertex(vertex);
        return indegrees[vertex];
    }

    public int[] inDegrees() {
        return indegrees.clone();
    }

    public int vertexCount() {
        return adjacency.size();
    }

    public int arcCount() {
        return arcCount;
    }

    private void requireVertex(int vertex) {
        GraphValidation.requireVertex(vertex, vertexCount(), "Вершина");
    }
}
