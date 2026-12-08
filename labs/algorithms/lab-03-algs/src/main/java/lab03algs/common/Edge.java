package lab03algs.common;

public record Edge(int from, int to, int weight) {

    public Edge {
        if (weight < 0) {
            throw new IllegalArgumentException("Стоимость ребра не может быть отрицательной");
        }
    }
}
