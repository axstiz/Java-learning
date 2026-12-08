package lab03algs.common;

public final class DisjointSet {

    private final int[] parent;
    private final int[] rank;

    public DisjointSet(int size) {
        GraphValidation.requirePositive(
                size,
                "Количество вершин должно быть положительным"
        );
        this.parent = new int[size];
        this.rank = new int[size];
        for (int vertex = 0; vertex < size; vertex++) {
            parent[vertex] = vertex;
        }
    }

    public int find(int vertex) {
        requireVertex(vertex);
        int root = vertex;
        while (parent[root] != root) {
            root = parent[root];
        }
        while (parent[vertex] != vertex) {
            int next = parent[vertex];
            parent[vertex] = root;
            vertex = next;
        }
        return root;
    }

    public boolean union(int first, int second) {
        int firstRoot = find(first);
        int secondRoot = find(second);
        if (firstRoot == secondRoot) {
            return false;
        }
        if (rank[firstRoot] < rank[secondRoot]) {
            int temporary = firstRoot;
            firstRoot = secondRoot;
            secondRoot = temporary;
        }
        parent[secondRoot] = firstRoot;
        if (rank[firstRoot] == rank[secondRoot]) {
            rank[firstRoot]++;
        }
        return true;
    }

    private void requireVertex(int vertex) {
        GraphValidation.requireVertex(vertex, parent.length, "Вершина");
    }
}
