package lab03algs;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import lab03algs.common.ArrayQueue;
import lab03algs.common.DirectedGraph;
import lab03algs.common.GraphValidation;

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
        GraphValidation.requireNonNegative(m, "Количество дуг не может быть отрицательным");

        DirectedGraph graph = new DirectedGraph(n);
        System.out.println("Введите " + m + " дуг зависимостей (u v):");
        for (int i = 0; i < m; i++) {
            graph.addArc(scanner.nextInt(), scanner.nextInt());
        }
        printResult(graph);
    }

    public static void runCheck() {
        DirectedGraph graph = new DirectedGraph(6);
        graph.addArc(0, 3);
        graph.addArc(1, 3);
        graph.addArc(2, 4);
        graph.addArc(3, 5);
        graph.addArc(4, 5);

        System.out.println("Тест из задания: n=" + graph.vertexCount()
                + ", m=" + graph.arcCount());
        printResult(graph);

        DirectedGraph cycle = new DirectedGraph(3);
        cycle.addArc(0, 1);
        cycle.addArc(1, 2);
        cycle.addArc(2, 0);

        System.out.println("Тест с циклом: n=3, m=3, дуги 0->1, 1->2, 2->0");
        printResult(cycle);
    }

    public static void printResult(DirectedGraph graph) {
        List<List<Integer>> layers = buildLayers(graph);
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

    public static List<List<Integer>> buildLayers(DirectedGraph graph) {
        int[] indegree = graph.inDegrees();
        ArrayQueue<Integer> queue = new ArrayQueue<>();
        for (int vertex = 0; vertex < graph.vertexCount(); vertex++) {
            if (indegree[vertex] == 0) {
                queue.add(vertex);
            }
        }

        List<List<Integer>> layers = new ArrayList<>();
        int processed = 0;
        while (!queue.isEmpty()) {
            int layerSize = queue.size();
            List<Integer> layer = new ArrayList<>(layerSize);
            for (int i = 0; i < layerSize; i++) {
                int vertex = queue.pop();
                layer.add(vertex);
                for (int dependent : graph.neighbors(vertex)) {
                    indegree[dependent]--;
                    if (indegree[dependent] == 0) {
                        queue.add(dependent);
                    }
                }
            }
            layers.add(layer);
            processed += layerSize;
        }
        if (processed < graph.vertexCount()) {
            return null;
        }
        return layers;
    }
}
