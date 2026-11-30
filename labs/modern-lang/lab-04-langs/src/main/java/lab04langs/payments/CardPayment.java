package lab04langs.payments;

import java.time.LocalDate;
import java.util.Objects;

public class CardPayment extends Payment {

    private final String cardNumber;

    public CardPayment(double amount, LocalDate date, String purpose, String cardNumber) {
        super(amount, date, purpose);
        if (cardNumber == null || cardNumber.isBlank()) {
            throw new IllegalArgumentException("Номер карты не может быть пустым");
        }
        this.cardNumber = cardNumber;
    }

    @Override
    public double calculateCommission() {
        return getAmount() * 0.02;
    }

    @Override
    public String getDescription() {
        return "Платеж картой •••• " + cardNumber + ", комиссия 2% от суммы";
    }

    @Override
    public String toString() {
        return super.toString() + ", cardNumber='" + cardNumber + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!super.equals(o)) {
            return false;
        }
        CardPayment that = (CardPayment) o;
        return cardNumber.equals(that.cardNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), cardNumber);
    }
}
