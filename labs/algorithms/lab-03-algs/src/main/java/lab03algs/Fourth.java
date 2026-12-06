package lab03algs;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Fourth {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Консольное приложение 'Расписание экзаменов' ===");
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
                    System.out.println("Слои топологической сортировки по алгоритму Кана");
                    System.out.println("Дуга u v означает, что дисциплина u должна быть сдана раньше v");
                    System.out.println("В одном слое собраны дисциплины, которые можно сдавать параллельно");
                    System.out.println("При наличии цикла выводится CYCLE");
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
        System.out.print("Введите n m: ");
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        if (m < 0) {
            throw new IllegalArgumentException("Количество дуг не может быть отрицательным");
        }

        int[][] edges = new int[m][2];
        System.out.println("Введите " + m + " дуг зависимостей (u v):");
        for (int i = 0; i < m; i++) {
            edges[i][0] = scanner.nextInt();
            edges[i][1] = scanner.nextInt();
        }
        printResult(n, edges);
    }

    public static void runCheck() {
        int n = 6;
        int[][] edges = {
                {0, 3},
                {1, 3},
                {2, 4},
                {3, 5},
                {4, 5}
        };
        System.out.println("Тест из задания: n=6, m=5");
        printResult(n, edges);

        System.out.println("Тест с циклом: n=3, m=3, дуги 0->1, 1->2, 2->0");
        printResult(3, new int[][]{{0, 1}, {1, 2}, {2, 0}});
    }

    public static void printResult(int n, int[][] edges) {
        if (n <= 0) {
            throw new IllegalArgumentException("Количество дисциплин должно быть положительным");
        }

        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        int[] indegree = new int[n];
        for (int[] edge : edges) {
            checkVertex(edge[0], n);
            checkVertex(edge[1], n);
            graph.get(edge[0]).add(edge[1]);
            indegree[edge[1]]++;
        }

        List<List<Integer>> layers = buildLayers(graph, indegree);
        if (layers == null) {
            System.out.println("CYCLE");
            return;
        }

        StringBuilder result = new StringBuilder("layers: ");
        for (int i = 0; i < layers.size(); i++) {
            if (i > 0) {
                result.append(" | ");
            }
            for (int j = 0; j < layers.get(i).size(); j++) {
                if (j > 0) {
                    result.append(" ");
                }
                result.append(layers.get(i).get(j));
            }
        }
        System.out.println(result);
    }

    public static List<List<Integer>> buildLayers(List<List<Integer>> graph, int[] indegree) {
        int n = graph.size();
        List<List<Integer>> layers = new ArrayList<>();

        List<Integer> current = new ArrayList<>();
        for (int vertex = 0; vertex < n; vertex++) {
            if (indegree[vertex] == 0) {
                current.add(vertex);
            }
        }

        int processed = 0;
        while (!current.isEmpty()) {
            layers.add(current);
            processed += current.size();

            List<Integer> next = new ArrayList<>();
            for (int vertex : current) {
                for (int dependent : graph.get(vertex)) {
                    indegree[dependent]--;
                    if (indegree[dependent] == 0) {
                        next.add(dependent);
                    }
                }
            }
            current = next;
        }
        if (processed < n) {
            return null;
        }
        return layers;
    }

    public static void checkVertex(int vertex, int n) {
        if (vertex < 0 || vertex >= n) {
            throw new IllegalArgumentException("Вершина " + vertex + " вне диапазона [0; " + (n - 1) + "]");
        }
    }
}
