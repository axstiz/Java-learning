package lab04langs;

import java.util.Scanner;

public class First {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Консольное приложение 'Датчик температуры' ===");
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
                    System.out.println("Программа моделирует датчик температуры с проверкой допустимого диапазона");
                    System.out.println("Границы диапазона считаются допустимыми");
                    System.out.println("Разработчик: Вахрушев Матвей Евгеньевич [РИ-250912]");
                    System.out.println("---------------------------------------------------");
                }
                case "do" -> {
                    System.out.println("\n--- Запуск программы ---");
                    demonstrateSensors();
                }
                case "exit" -> {
                    System.out.println("Выход из программы. Пока!");
                    return;
                }
                default -> System.out.println("Ошибка: неизвестная команда! Используйте: info, do или exit.");
            }
        }
    }

    public static void demonstrateSensors() {
        TemperatureSensor room = new TemperatureSensor("Датчик-1", "Кабинет 101", 21.5, -10.0, 40.0);
        TemperatureSensor street = new TemperatureSensor("Датчик-2", "Улица", -2.0, -30.0, 35.0);
        TemperatureSensor server = new TemperatureSensor("Датчик-3", "Серверная", 18.0, 10.0, 30.0);

        System.out.println("\n--- Описание датчиков ---");
        System.out.println(room.getDescription());
        System.out.println(street.getDescription());
        System.out.println(server.getDescription());

        System.out.println("\n--- Обновление показаний (включая границы диапазона) ---");
        room.updateReading(-10.0);
        street.updateReading(35.0);
        server.updateReading(24.5);
        System.out.println(room.getDescription());
        System.out.println(street.getDescription());
        System.out.println(server.getDescription());
        System.out.println("Текущая температура Датчик-3: "
                + String.format("%.1f", server.getCurrentTemperature()));

        System.out.println("\n--- Проверка исключений ---");
        try {
            room.updateReading(40.1);
            System.out.println("обновление вне диапазона: исключение не выброшено");
        } catch (IllegalArgumentException e) {
            System.out.println("обновление вне диапазона: " + e.getMessage());
        }
        try {
            new TemperatureSensor("", "Кабинет", 20.0, -10.0, 40.0);
            System.out.println("пустое название: исключение не выброшено");
        } catch (IllegalArgumentException e) {
            System.out.println("пустое название: " + e.getMessage());
        }
        try {
            new TemperatureSensor("Датчик", "", 20.0, -10.0, 40.0);
            System.out.println("пустое помещение: исключение не выброшено");
        } catch (IllegalArgumentException e) {
            System.out.println("пустое помещение: " + e.getMessage());
        }
        try {
            new TemperatureSensor("Датчик", "Кабинет", 20.0, 40.0, -10.0);
            System.out.println("неверный диапазон: исключение не выброшено");
        } catch (IllegalArgumentException e) {
            System.out.println("неверный диапазон: " + e.getMessage());
        }
    }
}
