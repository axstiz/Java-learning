package lab04langs;

import lab04langs.payments.BankTransferPayment;
import lab04langs.payments.CardPayment;
import lab04langs.payments.CashPayment;
import lab04langs.payments.Payment;

import java.time.LocalDate;
import java.util.Scanner;

public class Fourth {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Консольное приложение 'Общая комиссия по платежам' ===");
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
                    System.out.println("Программа обрабатывает массив платежей и считает общую комиссию");
                    System.out.println("Способ расчёта: сумма commission для всех объектов массива;");
                    System.out.println("наличные — 0%, карта — 2% от суммы, перевод — min(1% от суммы, 1000)");
                    System.out.println("Разработчик: Вахрушев Матвей Евгеньевич [РИ-250912]");
                    System.out.println("---------------------------------------------------");
                }
                case "do" -> {
                    System.out.println("\n--- Запуск программы ---");
                    processPayments();
                }
                case "exit" -> {
                    System.out.println("Выход из программы. Пока!");
                    return;
                }
                default -> System.out.println("Ошибка: неизвестная команда! Используйте: info, do или exit.");
            }
        }
    }

    public static void processPayments() {
        LocalDate date = LocalDate.of(2026, 11, 20);
        Payment[] payments = {
                new CashPayment(1500.0, date, "Обед", true),
                new CashPayment(320.5, date, "Кофе", false),
                new CardPayment(9990.0, date, "Ноутбук", "4242"),
                new CardPayment(1250.0, date, "Книги", "1111"),
                new BankTransferPayment(150000.0, date, "Аренда", "Сбербанк"),
                new BankTransferPayment(5000.0, date, "Перевод", "Т-Банк")
        };

        double totalAmount = 0.0;
        double totalCommission = 0.0;
        System.out.println("\n--- Обработка массива одним циклом ---");
        for (Payment payment : payments) {
            double commission = payment.calculateCommission();
            System.out.println(payment + " | комиссия: " + String.format("%.2f", commission));
            totalAmount += payment.getAmount();
            totalCommission += commission;
        }
        System.out.println("\nОбщая сумма платежей: " + String.format("%.2f", totalAmount));
        System.out.println("Общая комиссия: " + String.format("%.2f", totalCommission));
        System.out.println("Итого к зачислению: " + String.format("%.2f", totalAmount - totalCommission));
    }
}
