package com.abdulrahim.wallet.walllet;

import com.abdulrahim.wallet.wallet.dto.PageResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PageResponseTest {

    @Test
    void roundsUpWhenWalletsAreLeftOver() {
        long totalPages = PageResponse.calculateTotalPages(100, 30);

        assertEquals(4, totalPages);
    }

    @Test
    void addNoExtraPageWhenWalletsDivideEvenly() {
        long totalPages = PageResponse.calculateTotalPages(90, 30);

        assertEquals(3, totalPages);
    }

    @Test
    void returnZeroPagesWhenThereAreNoWallets() {
        long totalPages = PageResponse.calculateTotalPages(0, 30);

        assertEquals(0, totalPages);
    }
}
