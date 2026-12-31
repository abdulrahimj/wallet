package com.abdulrahim.wallet.fee;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class FeeRuleTest {

    FeeRule walletRule = new FeeRule(
            new BigDecimal("0.005"),
            new BigDecimal("1"),
            new BigDecimal("20")
    );

    @Test
    void chargesTheMinimumForASmallAmount() {
        BigDecimal fee = walletRule.calculate(new BigDecimal("100"));

        assertThat(fee).isEqualByComparingTo("1");
    }

    @Test
    void chargesThePercentageForANormalAmount() {
        BigDecimal fee = walletRule.calculate(new BigDecimal("1000"));

        assertThat(fee).isEqualByComparingTo("5");
    }

    @Test
    void chargesTheMaximumForALargeAmount() {
        BigDecimal fee = walletRule.calculate(new BigDecimal("10000"));

        assertThat(fee).isEqualByComparingTo("20");
    }

    @Test
    void rejectsAZeroAmount() {
        assertThatThrownBy(() -> walletRule.calculate(BigDecimal.ZERO))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void rejectsANegativeAmount() {
        assertThatThrownBy(() -> walletRule.calculate(new BigDecimal("-50")))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
