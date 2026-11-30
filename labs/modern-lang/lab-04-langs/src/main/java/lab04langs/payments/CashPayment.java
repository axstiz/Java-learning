package lab04langs.payments;

import java.time.LocalDate;
import java.util.Objects;

public class CashPayment extends Payment {

    private final boolean change;

    public CashPayment(double amount, LocalDate date, String purpose, boolean change) {
        super(amount, date, purpose);
        this.change = change;
    }

    @Override
    public double calculateCommission() {
        return 0.0;
    }

    @Override
    public String getDescription() {
        return "Наличный платеж, сдача: " + (change ? "да" : "нет") + ", комиссия 0%";
    }

    @Override
    public String toString() {
        return super.toString() + ", change=" + change + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!super.equals(o)) {
            return false;
        }
        CashPayment that = (CashPayment) o;
        return change == that.change;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), change);
    }
}
