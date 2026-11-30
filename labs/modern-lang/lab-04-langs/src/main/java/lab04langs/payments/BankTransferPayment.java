package lab04langs.payments;

import java.time.LocalDate;
import java.util.Objects;

public class BankTransferPayment extends Payment {

    private static final double MAX_COMMISSION = 1000.0;

    private final String bankName;

    public BankTransferPayment(double amount, LocalDate date, String purpose, String bankName) {
        super(amount, date, purpose);
        if (bankName == null || bankName.isBlank()) {
            throw new IllegalArgumentException("Название банка не может быть пустым");
        }
        this.bankName = bankName;
    }

    @Override
    public double calculateCommission() {
        return Math.min(getAmount() * 0.01, MAX_COMMISSION);
    }

    @Override
    public String getDescription() {
        return "Перевод через " + bankName + ", комиссия 1% от суммы, но не более 1000";
    }

    @Override
    public String toString() {
        return super.toString() + ", bankName='" + bankName + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!super.equals(o)) {
            return false;
        }
        BankTransferPayment that = (BankTransferPayment) o;
        return bankName.equals(that.bankName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), bankName);
    }
}
