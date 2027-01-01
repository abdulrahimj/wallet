package com.abdulrahim.wallet.fee;

import java.math.BigDecimal;

public interface FeePolicy {

    BigDecimal calculate(BigDecimal amount);
}
