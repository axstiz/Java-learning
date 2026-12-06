package ru.urfu.student.kinetics.app;

import ru.urfu.student.kinetics.exception.DuplicateBodyException;
import ru.urfu.student.kinetics.exception.EnergyCalculationException;
import ru.urfu.student.kinetics.model.Body;
import ru.urfu.student.kinetics.model.EnergySnapshot;
import ru.urfu.student.kinetics.model.MaterialPoint;
import ru.urfu.student.kinetics.model.RotatingDisk;
import ru.urfu.student.kinetics.service.BodyRepository;
import ru.urfu.student.kinetics.service.EnergyService;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Path DATA_FILE = Path.of("bodies.csv");

    public static void main(String[] args) {
        BodyRepository repository;
        try {
            repository = new BodyRepository(DATA_FILE);
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Не удалось загрузить данные из " + DATA_FILE + ": " + e.getMessage());
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Консольное приложение 'Кинетическая энергия тел' ===");
        System.out.println("Файл данных: " + DATA_FILE.toAbsolutePath());
        System.out.println("Загружено тел: " + repository.getAll().size());
        System.out.println("Доступные команды: info, do, add, errors, exit");
        runMenu(scanner, repository);
    }

    public static void runMenu(Scanner scanner, BodyRepository repository) {
        while (true) {
            System.out.print("\nВведите команду: ");
            String command = scanner.next().trim().toLowerCase();

            switch (command) {
                case "info" -> printInfo();
                case "do" -> {
                    System.out.println("\n--- Запуск программы ---");
                    demonstrateBodies(repository.getAll());
                }
                case "add" -> {
                    System.out.println("\n--- Добавление тела ---");
                    addBody(scanner, repository);
                }
                case "errors" -> {
                    System.out.println("\n--- Демонстрация исключений ---");
                    demonstrateErrors();
                }
                case "exit" -> {
                    System.out.println("Выход из программы. Пока!");
                    return;
                }
                default -> System.out.println("Ошибка: неизвестная команда! Используйте: info, do, add, errors или exit.");
            }
        }
    }

    public static void printInfo() {
        System.out.println("\n--- Информация о программе ---");
        System.out.println("Предметная область: физические тела и их кинетическая энергия");
        System.out.println("Продолжение проекта из лабораторных работ №4–7");
        System.out.println("Maven-проект, Java 21, библиотека Apache Commons CSV 1.14.1");
        System.out.println("Корневой пакет: ru.urfu.student.kinetics");
        System.out.println("app       — запуск и меню");
        System.out.println("model     — Body, BodyType, MaterialPoint, RotatingDisk, EnergySnapshot");
        System.out.println("service   — EnergyService, BodyRepository, BodyCsvStorage");
        System.out.println("exception — собственные проверяемое и непроверяемое исключения");
        System.out.println("Данные: " + DATA_FILE + " — чтение при старте, запись после add");
        System.out.println("Разработчик: Вахрушев Матвей Евгеньевич [РИ-250912]");
        System.out.println("---------------------------------------------------");
    }

    public static void demonstrateBodies(List<Body> savedBodies) {
        Body[] bodies = savedBodies.toArray(new Body[0]);
        if (bodies.length == 0) {
            System.out.println("Коллекция пуста. Добавьте тело командой add.");
            return;
        }

        Body sample = bodies[0];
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
        MaterialPoint point = new MaterialPoint("Точка 1", 2.0, 3.0);
        MaterialPoint samePoint = new MaterialPoint("Точка 1", 2.0, 3.0);
        RotatingDisk disk = new RotatingDisk("Диск 1", 4.0, 0.2, 5.0);
        RotatingDisk otherDisk = new RotatingDisk("Диск 1", 4.0, 0.3, 5.0);
        Body otherClass = new RotatingDisk("Точка 1", 2.0, 0.2, 3.0);
        System.out.println(point);
        System.out.println(disk);
        System.out.println("equals (одинаковые): " + point.equals(samePoint));
        System.out.println("hashCode совпадает: " + (point.hashCode() == samePoint.hashCode()));
        System.out.println("equals (другое поле): " + disk.equals(otherDisk));
        System.out.println("equals (другой класс): " + point.equals(otherClass));
    }

    public static void addBody(Scanner scanner, BodyRepository repository) {
        System.out.print("Тип тела (1 — материальная точка, 2 — вращающийся диск): ");
        String type = scanner.next();

        System.out.print("Название (одним словом): ");
        String name = scanner.next();

        try {
            Body body;
            if (type.equals("1")) {
                double mass = readDouble(scanner, "Масса: ");
                double speed = readDouble(scanner, "Скорость: ");
                body = new MaterialPoint(name, mass, speed);
            } else if (type.equals("2")) {
                double mass = readDouble(scanner, "Масса: ");
                double radius = readDouble(scanner, "Радиус: ");
                double angularVelocity = readDouble(scanner, "Угловая скорость: ");
                body = new RotatingDisk(name, mass, radius, angularVelocity);
            } else {
                System.out.println("Ошибка: неизвестный тип тела. Используйте 1 или 2.");
                return;
            }
            repository.add(body);
            System.out.println("Тело '" + body.getName() + "' сохранено. Всего тел: "
                    + repository.getAll().size());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка ввода числа: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка параметров тела: " + e.getMessage());
        } catch (DuplicateBodyException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(scanner.next().replace(',', '.'));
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
