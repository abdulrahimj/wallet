package com.abdulrahim.wallet.wallet.dto;

import com.abdulrahim.wallet.wallet.domain.Wallet;

import java.math.BigDecimal;
import java.util.UUID;

public record WalletResponse(UUID id, UUID ownerId, BigDecimal balance) {

    public static WalletResponse from(Wallet wallet) {
        return new WalletResponse(wallet.id(), wallet.ownerId(), wallet.balance());
    }
}
