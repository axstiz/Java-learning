package lab03algs.common;

public final class GraphValidation {

    private GraphValidation() {
    }

    public static void requirePositive(int value, String message) {
        if (value <= 0) {
            throw new IllegalArgumentException(message);
        }
    }

    public static void requireVertex(int vertex, int vertexCount, String name) {
        if (vertex < 0 || vertex >= vertexCount) {
            throw new IllegalArgumentException(
                    name + " " + vertex + " вне диапазона [0; " + (vertexCount - 1) + "]"
            );
        }
    }

    public static void requireNonNegative(int value, String message) {
        if (value < 0) {
            throw new IllegalArgumentException(message);
        }
    }
}
