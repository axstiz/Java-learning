package lab03algs;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import lab03algs.common.ArrayStack;
import lab03algs.common.DirectedGraph;
import lab03algs.common.GraphValidation;

public class First {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Консольное приложение 'Резервные серверы' ===");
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
                    System.out.println("Обход ориентированного графа в глубину с явным стеком от вершины s");
                    System.out.println("Выводятся массив достижимости и порядок завершения обработки вершин");
                    System.out.println("Соседи перебираются в порядке ввода рёбер — от этого зависит порядок завершения");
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
        GraphValidation.requireNonNegative(m, "Количество рёбер не может быть отрицательным");

        DirectedGraph graph = new DirectedGraph(n);
        System.out.println("Введите " + m + " рёбер (u v):");
        for (int i = 0; i < m; i++) {
            graph.addArc(scanner.nextInt(), scanner.nextInt());
        }
        printResult(s, graph);
    }

    public static void runCheck() {
        DirectedGraph graph = new DirectedGraph(6);
        graph.addArc(0, 1);
        graph.addArc(0, 2);
        graph.addArc(1, 3);
        graph.addArc(2, 3);
        graph.addArc(3, 1);
        graph.addArc(3, 4);
        graph.addArc(5, 4);

        System.out.println("Тест из задания: n=" + graph.vertexCount()
                + ", m=" + graph.arcCount() + ", s=0");
        printResult(0, graph);
    }

    public static void printResult(int start, DirectedGraph graph) {
        GraphValidation.requireVertex(start, graph.vertexCount(), "Стартовая вершина");

        boolean[] reachable = new boolean[graph.vertexCount()];
        int[] finishOrder = dfs(graph, start, reachable);
        System.out.println("reachable: " + Arrays.toString(reachable));
        System.out.println("finish order: " + Arrays.toString(finishOrder));
    }

    public static int[] dfs(DirectedGraph graph, int start, boolean[] reachable) {
        boolean[] visited = new boolean[graph.vertexCount()];
        int[] finishOrder = new int[graph.vertexCount()];
        int finishCount = 0;

        ArrayStack<DfsFrame> stack = new ArrayStack<>();
        visited[start] = true;
        reachable[start] = true;
        stack.push(new DfsFrame(start, graph.neighbors(start)));

        while (!stack.isEmpty()) {
            DfsFrame frame = stack.peek();
            if (frame.hasNext()) {
                int next = frame.nextVertex();
                if (!visited[next]) {
                    visited[next] = true;
                    reachable[next] = true;
                    stack.push(new DfsFrame(next, graph.neighbors(next)));
                }
            } else {
                finishOrder[finishCount++] = frame.vertex();
                stack.pop();
            }
        }
        return Arrays.copyOf(finishOrder, finishCount);
    }

    private static final class DfsFrame {

        private final int vertex;
        private final List<Integer> neighbors;
        private int nextIndex;

        private DfsFrame(int vertex, List<Integer> neighbors) {
            this.vertex = vertex;
            this.neighbors = neighbors;
        }

        private int vertex() {
            return vertex;
        }

        private boolean hasNext() {
            return nextIndex < neighbors.size();
        }

        private int nextVertex() {
            return neighbors.get(nextIndex++);
        }
    }
}
