package ru.urfu.student.kinetics.app;

import ru.urfu.student.kinetics.exception.DuplicateBodyException;
import ru.urfu.student.kinetics.exception.EnergyCalculationException;
import ru.urfu.student.kinetics.model.Body;
import ru.urfu.student.kinetics.model.EnergySnapshot;
import ru.urfu.student.kinetics.model.MaterialPoint;
import ru.urfu.student.kinetics.model.RotatingDisk;
import ru.urfu.student.kinetics.service.EnergyService;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Консольное приложение 'Кинетическая энергия тел' ===");
        System.out.println("Доступные команды: info, do, errors, exit");
        runMenu(scanner);
    }

    public static void runMenu(Scanner scanner) {
        while (true) {
            System.out.print("\nВведите команду: ");
            String command = scanner.next().trim().toLowerCase();

            switch (command) {
                case "info" -> printInfo();
                case "do" -> {
                    System.out.println("\n--- Запуск программы ---");
                    demonstrateBodies();
                }
                case "errors" -> {
                    System.out.println("\n--- Демонстрация исключений ---");
                    demonstrateErrors();
                }
                case "exit" -> {
                    System.out.println("Выход из программы. Пока!");
                    return;
                }
                default -> System.out.println("Ошибка: неизвестная команда! Используйте: info, do, errors или exit.");
            }
        }
    }

    public static void printInfo() {
        System.out.println("\n--- Информация о программе ---");
        System.out.println("Предметная область: физические тела и их кинетическая энергия");
        System.out.println("Продолжение проекта из лабораторных работ №4–6");
        System.out.println("Корневой пакет: ru.urfu.student.kinetics");
        System.out.println("app       — запуск и меню");
        System.out.println("model     — Body, BodyType, MaterialPoint, RotatingDisk, EnergySnapshot");
        System.out.println("service   — EnergyService: расчёты, отчёт, сортировка, switch по BodyType");
        System.out.println("exception — собственные проверяемое и непроверяемое исключения");
        System.out.println("Стандартные исключения: IllegalArgumentException и IllegalStateException");
        System.out.println("Разработчик: Вахрушев Матвей Евгеньевич [РИ-250912]");
        System.out.println("---------------------------------------------------");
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
        for (Body body : bodies) {
            System.out.println(body + " | " + body.getDescription()
                    + " | E=" + String.format("%.3f", body.kineticEnergy()));
        }

        try {
            double totalEnergy = EnergyService.totalEnergy(bodies);
            System.out.println("Суммарная кинетическая энергия: " + String.format("%.3f", totalEnergy) + " Дж");
        } catch (EnergyCalculationException e) {
            System.out.println("Ошибка расчёта суммарной энергии: " + e.getMessage());
        }

        System.out.println("\n--- Сортировка тел по энергии (Comparable у Body) ---");
        Body[] sortedBodies = Arrays.copyOf(bodies, bodies.length);
        Arrays.sort(sortedBodies);
        for (Body body : sortedBodies) {
            System.out.println("E=" + String.format("%.3f", body.kineticEnergy()) + " | " + body);
        }

        System.out.println("\n--- Отчёт: record EnergySnapshot и enum BodyType ---");
        try {
            List<EnergySnapshot> snapshots = EnergyService.buildReport(bodies);
            System.out.println("До сортировки:");
            for (EnergySnapshot snapshot : snapshots) {
                System.out.println(snapshot);
            }
            System.out.println("После сортировки (Comparable у record):");
            EnergyService.printSorted(snapshots);
        } catch (EnergyCalculationException e) {
            System.out.println("Ошибка построения отчёта: " + e.getMessage());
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
    }

    public static void demonstrateErrors() {
        try {
            new MaterialPoint("Точка", 0.0, 1.0);
            System.out.println("нулевая масса: исключение не выброшено");
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException: " + e.getMessage());
        }

        try {
            EnergyService.buildReport(new Body[0]);
            System.out.println("пустой отчёт: исключение не выброшено");
        } catch (IllegalStateException e) {
            System.out.println("IllegalStateException: " + e.getMessage());
        } catch (EnergyCalculationException e) {
            System.out.println("EnergyCalculationException: " + e.getMessage());
        }

        try {
            Body[] overloaded = {new MaterialPoint("Перегруз", 1.0, 1e308)};
            EnergyService.buildReport(overloaded);
            System.out.println("переполнение: исключение не выброшено");
        } catch (EnergyCalculationException e) {
            System.out.println("EnergyCalculationException: " + e.getMessage());
        }

        try {
            Body[] duplicates = {
                    new MaterialPoint("Точка 1", 2.0, 3.0),
                    new RotatingDisk("Точка 1", 4.0, 0.2, 5.0)
            };
            EnergyService.buildReport(duplicates);
            System.out.println("дубли имён: исключение не выброшено");
        } catch (DuplicateBodyException e) {
            System.out.println("DuplicateBodyException: " + e.getMessage());
        } catch (EnergyCalculationException e) {
            System.out.println("EnergyCalculationException: " + e.getMessage());
        }
    }
}
