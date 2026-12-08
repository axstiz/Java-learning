package lab03algs;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

import lab03algs.common.Edge;
import lab03algs.common.GraphValidation;
import lab03algs.common.MinPriorityQueue;
import lab03algs.common.WeightedGraph;

public class Second {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Консольное приложение 'Несвязный архипелаг' ===");
        System.out.println("Доступные команды: info, do, check, exit");
        runMenu(scanner);
    }

    public static void runMenu(Scanner scanner) {
        while (true) {
            System.out.print("\nВведите команду: ");
            String command = scanner.next().trim().toLowerCase();

            switch (command) {
                case "info" -> {
                    System.out.println("\n--- Информация о программе ---");
                    System.out.println("Алгоритм Дейкстры находит минимальную стоимость переправ от порта s");
                    System.out.println("Переправы считаются двусторонними, недостижимые острова помечаются -1");
                    System.out.println("Дополнительно выводится количество недостижимых вершин");
                    System.out.println("Разработчик: Вахрушев Матвей Евгеньевич [РИ-250912]");
                    System.out.println("---------------------------------------------------");
                }
                case "do" -> {
                    System.out.println("\n--- Запуск программы ---");
                    try {
                        solveFromInput(scanner);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                }
                case "check" -> {
                    System.out.println("\n--- Запуск проверки ---");
                    runCheck();
                }
                case "exit" -> {
                    System.out.println("Выход из программы. Пока!");
                    return;
                }
                default -> System.out.println("Ошибка: неизвестная команда! Используйте: info, do, check или exit.");
            }
        }
    }

    public static void solveFromInput(Scanner scanner) {
        System.out.print("Введите n m s: ");
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int s = scanner.nextInt();
        GraphValidation.requireNonNegative(m, "Количество переправ не может быть отрицательным");

        WeightedGraph graph = new WeightedGraph(n);
        System.out.println("Введите переправы (u v w), всего " + m + ":");
        for (int i = 0; i < m; i++) {
            int from = scanner.nextInt();
            int to = scanner.nextInt();
            int weight = scanner.nextInt();
            graph.addUndirectedEdge(from, to, weight);
        }
        printResult(s, graph);
    }

    public static void runCheck() {
        WeightedGraph graph = new WeightedGraph(6);
        graph.addUndirectedEdge(0, 1, 3);
        graph.addUndirectedEdge(1, 2, 4);
        graph.addUndirectedEdge(3, 4, 2);
        graph.addUndirectedEdge(4, 5, 2);

        System.out.println("Тест из задания: n=" + graph.vertexCount() + ", m=4, s=0");
        printResult(0, graph);
    }

    public static void printResult(int start, WeightedGraph graph) {
        GraphValidation.requireVertex(start, graph.vertexCount(), "Порт");

        int[] distances = dijkstra(graph, start);
        int unreachable = 0;
        for (int distance : distances) {
            if (distance == -1) {
                unreachable++;
            }
        }
        System.out.println("distances: " + Arrays.toString(distances));
        System.out.println("unreachable=" + unreachable);
    }

    public static int[] dijkstra(WeightedGraph graph, int start) {
        int vertexCount = graph.vertexCount();
        int[] distances = new int[vertexCount];
        Arrays.fill(distances, -1);
        boolean[] used = new boolean[vertexCount];

        MinPriorityQueue<NodeDistance> queue = new MinPriorityQueue<>(
                Comparator.comparingInt(NodeDistance::distance)
        );
        distances[start] = 0;
        queue.add(new NodeDistance(0, start));

        while (!queue.isEmpty()) {
            NodeDistance current = queue.pop();
            int vertex = current.vertex();
            if (used[vertex]) {
                continue;
            }
            used[vertex] = true;

            for (Edge edge : graph.neighbors(vertex)) {
                int next = edge.to();
                int weight = edge.weight();
                int candidate = current.distance() + weight;
                if (!used[next] && (distances[next] == -1 || candidate < distances[next])) {
                    distances[next] = candidate;
                    queue.add(new NodeDistance(candidate, next));
                }
            }
        }
        return distances;
    }

    private record NodeDistance(int distance, int vertex) {
    }
}
