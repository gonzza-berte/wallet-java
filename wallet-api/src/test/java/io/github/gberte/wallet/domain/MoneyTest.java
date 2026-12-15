package io.github.gberte.wallet.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

public class MoneyTest {
    @Test
    void montosConDistintasEscalasSonIguales(){
        assertThat(Money.of("1.0", "ARS")).isEqualTo(Money.of("1.00", "ARS"));
    }

    @Test
    void noPermiteSumarMonedasDistintas(){
        var pesos = Money.of("10", "ARS");
        var dolares = Money.of("10", "USD");

        assertThatThrownBy(()-> pesos.plus(dolares))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("ARS");
    }

    @Test
    void plusSumaBienDecimales(){
        var val1 = Money.of("10.50", "ARS");
        var val2 = Money.of("0.25", "ARS");
        var expectedResult = Money.of("10.75", "ARS");

        assertThat(val1.plus(val2)).isEqualTo(expectedResult);
    }

    @Test
    void minusRestaBienDecimales(){
        var val1 = Money.of("10.50", "ARS");
        var val2 = Money.of("0.25", "ARS");
        var expectedResult = Money.of("10.25", "ARS");

        assertThat(val1.minus(val2)).isEqualTo(expectedResult);
    }

    @Test
    void minusRestaBienDecimalesYDaNegativo(){
        var val1 = Money.of("10.50", "ARS");
        var val2 = Money.of("11", "ARS");
        var expectedResult = Money.of("-0.5", "ARS");

        assertThat(val1.minus(val2)).isEqualTo(expectedResult);
    }

    @Test
    void minusLanzaExcepcionConMonedasDitintas(){
        var val1 = Money.of("10.50", "ARS");
        var val2 = Money.of("11", "USD");

        assertThatThrownBy(()-> val1.minus(val2))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void isNegativeConPositivo(){
        var val = Money.of("10", "ARS");

        assertFalse(val.isNegative());
    }

    @Test
    void isNegativeConCero(){
        var val = Money.of("0", "ARS");

        assertFalse(val.isNegative());
    }

    @Test
    void isNegativeConNegativo(){
        var val = Money.of("-10", "ARS");

        assertTrue(val.isNegative());
    }

    @Test
    void isGreaterThanOrEqualToEsTrueSiEsMayor() {
        assertThat(Money.of("150.00", "ARS").isGreaterThanOrEqualTo(Money.of("100.00", "ARS"))).isTrue();
    }

    @Test
    void isGreaterThanOrEqualToEsTrueSiSonIguales() {
        assertThat(Money.of("10.5", "ARS").isGreaterThanOrEqualTo(Money.of("10.50", "ARS"))).isTrue();
    }

    @Test
    void isGreaterThanOrEqualToEsFalseSiEsMenor() {
        assertThat(Money.of("49.99", "ARS").isGreaterThanOrEqualTo(Money.of("50.00", "ARS"))).isFalse();
    }

    @Test
    void isGreaterThanOrEqualToRechazaMonedasDistintas() {
        assertThatThrownBy(() -> Money.of("10", "ARS").isGreaterThanOrEqualTo(Money.of("10", "USD")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("monedas distintas");
    }

    @Test
    void rechazaMontosConMasDecimalesQueLosDeLaMoneda() {
        assertThatThrownBy(() -> Money.of("10.501", "ARS"))
                .isInstanceOf(ArithmeticException.class);
    }

    @Test
    void deberiaLanzarExcepcionCuandoElParametroEsNulo() {
        var val = Money.of("100.00", "ARS");
        assertThrows(NullPointerException.class, () -> val.isGreaterThanOrEqualTo(null));
    }

    @Test
    void NuevoMoneyConMontoNulo(){
        assertThatThrownBy(()->new Money(null, null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void CurrencyInvalido(){
        assertThatThrownBy(()->Money.of("10", "xxx1"))
                .isInstanceOf(IllegalArgumentException.class);
    }

}
