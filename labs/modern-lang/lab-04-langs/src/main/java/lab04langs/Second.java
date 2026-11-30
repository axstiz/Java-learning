package lab04langs;

import lab04langs.payments.BankTransferPayment;
import lab04langs.payments.CardPayment;
import lab04langs.payments.CashPayment;
import lab04langs.payments.Payment;

import java.time.LocalDate;
import java.util.Scanner;

public class Second {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Консольное приложение 'Иерархия платежей' ===");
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
                    System.out.println("Программа моделирует иерархию Payment -> CashPayment, CardPayment, BankTransferPayment");
                    System.out.println("Формулы комиссий: наличные — 0%; карта — 2% от суммы;");
                    System.out.println("банковский перевод — 1% от суммы, но не более 1000");
                    System.out.println("Разработчик: Вахрушев Матвей Евгеньевич [РИ-250912]");
                    System.out.println("---------------------------------------------------");
                }
                case "do" -> {
                    System.out.println("\n--- Запуск программы ---");
                    demonstratePayments();
                }
                case "exit" -> {
                    System.out.println("Выход из программы. Пока!");
                    return;
                }
                default -> System.out.println("Ошибка: неизвестная команда! Используйте: info, do или exit.");
            }
        }
    }

    public static void demonstratePayments() {
        LocalDate date = LocalDate.of(2026, 11, 15);
        Payment[] payments = {
                new CashPayment(1500.0, date, "Обед", true),
                new CashPayment(320.5, date, "Кофе", false),
                new CardPayment(9990.0, date, "Ноутбук", "4242"),
                new CardPayment(1250.0, date, "Книги", "1111"),
                new BankTransferPayment(150000.0, date, "Аренда", "Сбербанк"),
                new BankTransferPayment(5000.0, date, "Перевод", "Т-Банк")
        };

        System.out.println("\n--- Полиморфный вызов общих методов ---");
        for (Payment payment : payments) {
            System.out.println(payment.getDescription() + " | комиссия: "
                    + String.format("%.2f", payment.calculateCommission()));
        }

        System.out.println("\n--- toString / equals / hashCode ---");
        CashPayment sameAsFirst = new CashPayment(1500.0, date, "Обед", true);
        CashPayment otherChange = new CashPayment(1500.0, date, "Обед", false);
        Payment otherClass = new CardPayment(1500.0, date, "Обед", "4242");
        System.out.println(payments[0]);
        System.out.println(payments[2]);
        System.out.println(payments[4]);
        System.out.println("equals (одинаковые): " + payments[0].equals(sameAsFirst));
        System.out.println("hashCode совпадает: " + (payments[0].hashCode() == sameAsFirst.hashCode()));
        System.out.println("equals (другое поле): " + payments[0].equals(otherChange));
        System.out.println("equals (другой класс): " + payments[0].equals(otherClass));

        System.out.println("\n--- Проверка параметров конструкторов ---");
        try {
            new CashPayment(0.0, date, "Обед", true);
            System.out.println("нулевая сумма: исключение не выброшено");
        } catch (IllegalArgumentException e) {
            System.out.println("нулевая сумма: " + e.getMessage());
        }
        try {
            new CardPayment(100.0, date, "Обед", "");
            System.out.println("пустой номер карты: исключение не выброшено");
        } catch (IllegalArgumentException e) {
            System.out.println("пустой номер карты: " + e.getMessage());
        }
        try {
            new BankTransferPayment(100.0, null, "Обед", "Сбербанк");
            System.out.println("пустая дата: исключение не выброшено");
        } catch (IllegalArgumentException e) {
            System.out.println("пустая дата: " + e.getMessage());
        }
    }
}
