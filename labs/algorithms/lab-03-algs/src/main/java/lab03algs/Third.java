package lab03algs;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import lab03algs.common.DisjointSet;
import lab03algs.common.Edge;
import lab03algs.common.GraphValidation;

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
        GraphValidation.requireNonNegative(m, "Количество новых кабелей не может быть отрицательным");
        GraphValidation.requireNonNegative(k, "Количество работающих кабелей не может быть отрицательным");

        List<Edge> newEdges = new ArrayList<>();
        System.out.println("Введите новые кабели (u v w), всего " + m + ":");
        for (int i = 0; i < m; i++) {
            newEdges.add(new Edge(scanner.nextInt(), scanner.nextInt(), scanner.nextInt()));
        }

        List<Edge> existingEdges = new ArrayList<>();
        System.out.println("Введите работающие пары (u v), всего " + k + ":");
        for (int i = 0; i < k; i++) {
            existingEdges.add(new Edge(scanner.nextInt(), scanner.nextInt(), 0));
        }
        printResult(n, newEdges, existingEdges);
    }

    public static void runCheck() {
        List<Edge> newEdges = List.of(
                new Edge(0, 1, 100),
                new Edge(1, 2, 100),
                new Edge(2, 3, 4),
                new Edge(3, 4, 2),
                new Edge(0, 4, 20)
        );
        List<Edge> existingEdges = List.of(
                new Edge(0, 1, 0),
                new Edge(3, 4, 0)
        );

        System.out.println("Тест из задания: n=5, m=5, k=2");
        printResult(5, newEdges, existingEdges);
    }

    public static void printResult(int n, List<Edge> newEdges, List<Edge> existingEdges) {
        DisjointSet components = new DisjointSet(n);
        for (Edge edge : existingEdges) {
            components.union(edge.from(), edge.to());
        }

        List<Edge> sortedEdges = new ArrayList<>(newEdges);
        sortedEdges.sort(Comparator.comparingInt(Edge::weight));

        int additionalCost = 0;
        for (Edge edge : sortedEdges) {
            if (components.union(edge.from(), edge.to())) {
                additionalCost += edge.weight();
            }
        }
        System.out.println("additionalCost=" + additionalCost);
    }
}
