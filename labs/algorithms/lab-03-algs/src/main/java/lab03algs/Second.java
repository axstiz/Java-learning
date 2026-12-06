package lab03algs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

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
        if (m < 0) {
            throw new IllegalArgumentException("Количество переправ не может быть отрицательным");
        }

        int[][] edges = new int[m][3];
        System.out.println("Введите переправы (u v w), всего " + m + ":");
        for (int i = 0; i < m; i++) {
            edges[i][0] = scanner.nextInt();
            edges[i][1] = scanner.nextInt();
            edges[i][2] = scanner.nextInt();
        }
        printResult(n, s, edges);
    }

    public static void runCheck() {
        int n = 6;
        int s = 0;
        int[][] edges = {
                {0, 1, 3},
                {1, 2, 4},
                {3, 4, 2},
                {4, 5, 2}
        };
        System.out.println("Тест из задания: n=6, m=4, s=0");
        printResult(n, s, edges);
    }

    public static void printResult(int n, int s, int[][] edges) {
        if (n <= 0) {
            throw new IllegalArgumentException("Количество островов должно быть положительным");
        }
        if (s < 0 || s >= n) {
            throw new IllegalArgumentException("Порт " + s + " вне диапазона [0; " + (n - 1) + "]");
        }

        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int weight = edge[2];
            checkVertex(u, n);
            checkVertex(v, n);
            if (weight < 0) {
                throw new IllegalArgumentException("Стоимость переправы не может быть отрицательной");
            }
            graph.get(u).add(new int[]{v, weight});
            graph.get(v).add(new int[]{u, weight});
        }

        int[] distances = dijkstra(graph, s);
        int unreachable = 0;
        for (int distance : distances) {
            if (distance == -1) {
                unreachable++;
            }
        }
        System.out.println("distances: " + Arrays.toString(distances));
        System.out.println("unreachable=" + unreachable);
    }

    public static int[] dijkstra(List<List<int[]>> graph, int start) {
        int n = graph.size();
        int[] distances = new int[n];
        Arrays.fill(distances, -1);
        boolean[] used = new boolean[n];

        PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        distances[start] = 0;
        queue.add(new int[]{0, start});

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int distance = current[0];
            int vertex = current[1];
            if (used[vertex]) {
                continue;
            }
            used[vertex] = true;

            for (int[] edge : graph.get(vertex)) {
                int next = edge[0];
                int weight = edge[1];
                if (!used[next] && (distances[next] == -1 || distance + weight < distances[next])) {
                    distances[next] = distance + weight;
                    queue.add(new int[]{distances[next], next});
                }
            }
        }
        return distances;
    }

    public static void checkVertex(int vertex, int n) {
        if (vertex < 0 || vertex >= n) {
            throw new IllegalArgumentException("Вершина " + vertex + " вне диапазона [0; " + (n - 1) + "]");
        }
    }
}
