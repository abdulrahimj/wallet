package com.abdulrahim.wallet.wallet.domain;

import java.math.BigDecimal;
import java.util.UUID;

public record Wallet(UUID id, UUID ownerId, BigDecimal balance) {
}
