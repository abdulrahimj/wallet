package com.abdulrahim.wallet.fee;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record FeeRule(BigDecimal rate, BigDecimal minimum, BigDecimal maximum) implements FeePolicy {

    public BigDecimal calculate(BigDecimal amount) {
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        BigDecimal fee = amount.multiply(rate)
                .setScale(2, RoundingMode.HALF_UP);

        return fee.max(minimum).min(maximum);
    }
}
