package com.abdulrahim.wallet.fee;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

public class TransferTypeTest {

    @Test
    void usesTheWalletToWalletRule() {
        BigDecimal fee = TransferType.WALLET_TO_WALLET.fee(new BigDecimal("1000"));

        assertThat(fee).isEqualByComparingTo("5");
    }

    @Test
    void usesTheWithdrawalRule() {
        BigDecimal fee = TransferType.CASH_WITHDRAWAL.fee(new BigDecimal("1000"));

        assertThat(fee).isEqualByComparingTo("10");
    }
}
