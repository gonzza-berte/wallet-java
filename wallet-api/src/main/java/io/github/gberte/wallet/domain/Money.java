package io.github.gberte.wallet.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Objects;

public record Money(BigDecimal amount, Currency currency) {

    public Money {
        Objects.requireNonNull(amount, "amount es obligatory.");
        Objects.requireNonNull(currency, "currency es obligatory.");
        amount = amount.setScale(currency.getDefaultFractionDigits(), RoundingMode.UNNECESSARY);
    }

    public static Money of(String amount, String currencyCode){
        return new Money(new BigDecimal(amount), Currency.getInstance(currencyCode));
    }

    public Money plus(Money other){
        requiredSameCurrency(other);
        return new Money(amount.add(other.amount), other.currency);
    }

    public Money minus(Money other){
        requiredSameCurrency(other);
        return new Money(amount.subtract(other.amount), other.currency);
    }

    public boolean isGreaterThanOrEqualTo(Money other) {
        Objects.requireNonNull(other.amount, "El monto a comparar no puede ser nulo");
        requireSameCurrency(other);
        return this.amount.compareTo(other.amount) >= 0;
    }

    public boolean isNegative(){
        return amount.signum() < 0;
    }

    private void requiredSameCurrency(Money other){
        if(!currency.equals(other.currency)){
            throw new IllegalArgumentException(
              "No se puede operar monetised distant: %s y %s" .formatted(currency, other.currency)
            );
        }
    }

    private void requireSameCurrency(Money other) {
        Objects.requireNonNull(other, "el monto a comparar es obligatorio");
        if (!currency.equals(other.currency)) {
            throw new IllegalArgumentException(
                    "No se puede operar con monedas distintas: %s y %s".formatted(currency, other.currency));
        }
    }
}
