package lab03algs;

import java.util.Arrays;
import java.util.Scanner;

public class Third {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Консольное приложение 'Восстановление после аварии' ===");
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
                    System.out.println("Алгоритм Краскала ищет минимальный набор новых кабелей для связности сети");
                    System.out.println("Уже работающие кабели объединяют вершины бесплатно");
                    System.out.println("Новые кабели перебираются по возрастанию стоимости");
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
        System.out.print("Введите n m k: ");
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int k = scanner.nextInt();
        if (m < 0) {
            throw new IllegalArgumentException("Количество новых кабелей не может быть отрицательным");
        }
        if (k < 0) {
            throw new IllegalArgumentException("Количество работающих кабелей не может быть отрицательным");
        }

        int[][] newEdges = new int[m][3];
        System.out.println("Введите новые кабели (u v w), всего " + m + ":");
        for (int i = 0; i < m; i++) {
            newEdges[i][0] = scanner.nextInt();
            newEdges[i][1] = scanner.nextInt();
            newEdges[i][2] = scanner.nextInt();
        }

        int[][] existingEdges = new int[k][2];
        System.out.println("Введите работающие пары (u v), всего " + k + ":");
        for (int i = 0; i < k; i++) {
            existingEdges[i][0] = scanner.nextInt();
            existingEdges[i][1] = scanner.nextInt();
        }
        printResult(n, newEdges, existingEdges);
    }

    public static void runCheck() {
        int n = 5;
        int[][] newEdges = {
                {0, 1, 100},
                {1, 2, 100},
                {2, 3, 4},
                {3, 4, 2},
                {0, 4, 20}
        };
        int[][] existingEdges = {
                {0, 1},
                {3, 4}
        };
        System.out.println("Тест из задания: n=5, m=5, k=2");
        printResult(n, newEdges, existingEdges);
    }

    public static void printResult(int n, int[][] newEdges, int[][] existingEdges) {
        if (n <= 0) {
            throw new IllegalArgumentException("Количество вершин должно быть положительным");
        }

        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (int[] edge : existingEdges) {
            checkVertex(edge[0], n);
            checkVertex(edge[1], n);
            union(parent, edge[0], edge[1]);
        }

        int[][] sortedEdges = Arrays.copyOf(newEdges, newEdges.length);
        Arrays.sort(sortedEdges, (a, b) -> Integer.compare(a[2], b[2]));

        int additionalCost = 0;
        for (int[] edge : sortedEdges) {
            checkVertex(edge[0], n);
            checkVertex(edge[1], n);
            if (edge[2] < 0) {
                throw new IllegalArgumentException("Стоимость кабеля не может быть отрицательной");
            }
            if (union(parent, edge[0], edge[1])) {
                additionalCost += edge[2];
            }
        }
        System.out.println("additionalCost=" + additionalCost);
    }

    public static int find(int[] parent, int vertex) {
        while (parent[vertex] != vertex) {
            parent[vertex] = parent[parent[vertex]];
            vertex = parent[vertex];
        }
        return vertex;
    }

    public static boolean union(int[] parent, int first, int second) {
        int firstRoot = find(parent, first);
        int secondRoot = find(parent, second);
        if (firstRoot == secondRoot) {
            return false;
        }
        parent[secondRoot] = firstRoot;
        return true;
    }

    public static void checkVertex(int vertex, int n) {
        if (vertex < 0 || vertex >= n) {
            throw new IllegalArgumentException("Вершина " + vertex + " вне диапазона [0; " + (n - 1) + "]");
        }
    }
}
