package com.sample.calculator.operation.addition;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AdditionServiceTest {

    private final AdditionService additionService = new AdditionServiceImpl();

    @Test
    void addsTwoPositiveNumbers() {
        assertThat(additionService.add(new BigDecimal("2"), new BigDecimal("3")))
                .isEqualByComparingTo("5");
    }

    @Test
    void addsAPositiveAndANegativeNumber() {
        assertThat(additionService.add(new BigDecimal("-1.5"), new BigDecimal("1.5")))
                .isEqualByComparingTo("0");
    }

    @Test
    void addsZero() {
        assertThat(additionService.add(new BigDecimal("0"), new BigDecimal("4.25")))
                .isEqualByComparingTo("4.25");
    }

    @Test
    void addsDecimalOperandsWithoutRounding() {
        assertThat(additionService.add(new BigDecimal("1.10"), new BigDecimal("2.20")))
                .isEqualByComparingTo("3.30");
    }

    @Test
    void rejectsANullLeftOperand() {
        assertThatThrownBy(() -> additionService.add(null, BigDecimal.ONE))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("left");
    }

    @Test
    void rejectsANullRightOperand() {
        assertThatThrownBy(() -> additionService.add(BigDecimal.ONE, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("right");
    }
}
