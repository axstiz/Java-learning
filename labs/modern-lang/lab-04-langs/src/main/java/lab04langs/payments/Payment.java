package lab04langs.payments;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Payment {

    private final double amount;
    private final LocalDate date;
    private final String purpose;

    public Payment(double amount, LocalDate date, String purpose) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма платежа должна быть положительной");
        }
        if (date == null) {
            throw new IllegalArgumentException("Дата платежа не может быть пустой");
        }
        if (purpose == null || purpose.isBlank()) {
            throw new IllegalArgumentException("Назначение платежа не может быть пустым");
        }
        this.amount = amount;
        this.date = date;
        this.purpose = purpose;
    }

    public abstract double calculateCommission();

    public abstract String getDescription();

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getPurpose() {
        return purpose;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{amount=" + amount + ", date=" + date + ", purpose='" + purpose + "'";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Payment payment = (Payment) o;
        return Double.compare(amount, payment.amount) == 0
                && date.equals(payment.date)
                && purpose.equals(payment.purpose);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), amount, date, purpose);
    }
}
