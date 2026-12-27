package com.abdulrahim.wallet.wallet.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateWalletRequest(@NotNull(message = "Owner ID is required") UUID ownerId) {
}
