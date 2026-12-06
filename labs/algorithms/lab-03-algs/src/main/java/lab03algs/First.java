package lab03algs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Scanner;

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
        if (m < 0) {
            throw new IllegalArgumentException("Количество рёбер не может быть отрицательным");
        }

        int[][] edges = new int[m][2];
        System.out.println("Введите " + m + " рёбер (u v):");
        for (int i = 0; i < m; i++) {
            edges[i][0] = scanner.nextInt();
            edges[i][1] = scanner.nextInt();
        }
        printResult(n, s, edges);
    }

    public static void runCheck() {
        int n = 6;
        int s = 0;
        int[][] edges = {
                {0, 1},
                {0, 2},
                {1, 3},
                {2, 3},
                {3, 1},
                {3, 4},
                {5, 4}
        };
        System.out.println("Тест из задания: n=6, m=7, s=0");
        printResult(n, s, edges);
    }

    public static void printResult(int n, int s, int[][] edges) {
        if (n <= 0) {
            throw new IllegalArgumentException("Количество вершин должно быть положительным");
        }
        if (s < 0 || s >= n) {
            throw new IllegalArgumentException("Стартовая вершина " + s + " вне диапазона [0; " + (n - 1) + "]");
        }

        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            checkVertex(edge[0], n);
            checkVertex(edge[1], n);
            graph.get(edge[0]).add(edge[1]);
        }

        boolean[] reachable = new boolean[n];
        int[] finishOrder = dfs(graph, s, reachable);
        System.out.println("reachable: " + Arrays.toString(reachable));
        System.out.println("finish order: " + Arrays.toString(finishOrder));
    }

    public static int[] dfs(List<List<Integer>> graph, int start, boolean[] reachable) {
        int n = graph.size();
        boolean[] visited = new boolean[n];
        int[] finishOrder = new int[n];
        int finishCount = 0;

        Deque<int[]> stack = new ArrayDeque<>();
        visited[start] = true;
        reachable[start] = true;
        stack.push(new int[]{start, 0});

        while (!stack.isEmpty()) {
            int[] frame = stack.peek();
            int vertex = frame[0];

            if (frame[1] < graph.get(vertex).size()) {
                int next = graph.get(vertex).get(frame[1]);
                frame[1]++;
                if (!visited[next]) {
                    visited[next] = true;
                    reachable[next] = true;
                    stack.push(new int[]{next, 0});
                }
            } else {
                finishOrder[finishCount++] = vertex;
                stack.pop();
            }
        }
        return Arrays.copyOf(finishOrder, finishCount);
    }

    public static void checkVertex(int vertex, int n) {
        if (vertex < 0 || vertex >= n) {
            throw new IllegalArgumentException("Вершина " + vertex + " вне диапазона [0; " + (n - 1) + "]");
        }
    }
}
