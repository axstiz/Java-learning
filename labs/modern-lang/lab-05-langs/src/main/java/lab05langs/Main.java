package lab05langs;

import lab05langs.kinetics.Body;
import lab05langs.kinetics.MaterialPoint;
import lab05langs.kinetics.RotatingDisk;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Консольное приложение 'Кинетическая энергия тел' ===");
        System.out.println("Доступные команды: info, do, exit");
        runMenu(scanner);
    }

    public static void runMenu(Scanner scanner) {
        while (true) {
            System.out.print("\nВведите команду: ");
            String command = scanner.next().trim().toLowerCase();

            switch (command) {
                case "info" -> {
                    System.out.println("\n--- Информация о программе ---");
                    System.out.println("Предметная область: физические тела и их кинетическая энергия");
                    System.out.println("Продолжение проекта из лабораторной работы №4");
                    System.out.println("Body — абстрактный базовый класс с общими полями");
                    System.out.println("и контрактом kineticEnergy()/getDescription()");
                    System.out.println("Comparable<Body> задаёт естественный порядок по кинетической энергии,");
                    System.out.println("поэтому Arrays.sort сортирует объекты без отдельного Comparator");
                    System.out.println("Разработчик: Вахрушев Матвей Евгеньевич [РИ-250912]");
                    System.out.println("---------------------------------------------------");
                }
                case "do" -> {
                    System.out.println("\n--- Запуск программы ---");
                    demonstrateBodies();
                }
                case "exit" -> {
                    System.out.println("Выход из программы. Пока!");
                    return;
                }
                default -> System.out.println("Ошибка: неизвестная команда! Используйте: info, do или exit.");
            }
        }
    }

    public static void demonstrateBodies() {
        Body sample = new MaterialPoint("Точка", 1.0, 2.0);
        Body[] bodies = {
                new MaterialPoint("Точка 1", 2.0, 3.0),
                new MaterialPoint("Точка 2", 0.5, 10.0),
                new RotatingDisk("Диск 1", 4.0, 0.2, 5.0),
                new RotatingDisk("Диск 2", 2.0, 0.5, 8.0)
        };

        System.out.println("\n--- Переменная родительского типа ---");
        System.out.println(sample.getDescription() + " | E=" + String.format("%.3f", sample.kineticEnergy()));

        System.out.println("\n--- Массив общего типа и полиморфный вызов ---");
        double totalEnergy = 0.0;
        for (Body body : bodies) {
            System.out.println(body + " | " + body.getDescription()
                    + " | E=" + String.format("%.3f", body.kineticEnergy()));
            totalEnergy += body.kineticEnergy();
        }
        System.out.println("Суммарная кинетическая энергия: " + String.format("%.3f", totalEnergy) + " Дж");

        System.out.println("\n--- Сортировка по кинетической энергии (Comparable) ---");
        Body[] sorted = Arrays.copyOf(bodies, bodies.length);
        Arrays.sort(sorted);
        for (Body body : sorted) {
            System.out.println("E=" + String.format("%.3f", body.kineticEnergy()) + " | " + body);
        }

        System.out.println("\n--- toString / equals / hashCode ---");
        MaterialPoint sameAsFirst = new MaterialPoint("Точка 1", 2.0, 3.0);
        RotatingDisk otherRadius = new RotatingDisk("Диск 1", 4.0, 0.3, 5.0);
        Body otherClass = new RotatingDisk("Точка 1", 2.0, 0.2, 3.0);
        System.out.println(bodies[0]);
        System.out.println(bodies[2]);
        System.out.println("equals (одинаковые): " + bodies[0].equals(sameAsFirst));
        System.out.println("hashCode совпадает: " + (bodies[0].hashCode() == sameAsFirst.hashCode()));
        System.out.println("equals (другое поле): " + bodies[2].equals(otherRadius));
        System.out.println("equals (другой класс): " + bodies[0].equals(otherClass));

        System.out.println("\n--- Проверка параметров конструкторов ---");
        try {
            new MaterialPoint("Точка", 0.0, 1.0);
            System.out.println("нулевая масса: исключение не выброшено");
        } catch (IllegalArgumentException e) {
            System.out.println("нулевая масса: " + e.getMessage());
        }
        try {
            new MaterialPoint("Точка", 1.0, -1.0);
            System.out.println("отрицательная скорость: исключение не выброшено");
        } catch (IllegalArgumentException e) {
            System.out.println("отрицательная скорость: " + e.getMessage());
        }
        try {
            new RotatingDisk("Диск", 1.0, 0.0, 1.0);
            System.out.println("нулевой радиус: исключение не выброшено");
        } catch (IllegalArgumentException e) {
            System.out.println("нулевой радиус: " + e.getMessage());
        }
    }
}
