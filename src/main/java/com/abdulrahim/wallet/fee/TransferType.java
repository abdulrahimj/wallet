package com.abdulrahim.wallet.fee;

import java.math.BigDecimal;

public enum TransferType {

    WALLET_TO_WALLET(new FeeRule(
            new BigDecimal("0.005"), new BigDecimal("1"), new BigDecimal("20"))),

    CASH_WITHDRAWAL(new FeeRule(
            new BigDecimal("0.01"), new BigDecimal("2"), new BigDecimal("30")
    )),

    MERCHANT_PAYMENT(new FeeRule(
            new BigDecimal("0.0025"), new BigDecimal("0.50"), new BigDecimal("15")
    ));

    private final FeePolicy feeRule;

    TransferType(FeePolicy feeRule) {
        this.feeRule = feeRule;
    }

    public BigDecimal fee(BigDecimal amount) {

        return feeRule.calculate(amount);
    }
}
