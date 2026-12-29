package com.abdulrahim.wallet.wallet.dto;

import java.util.List;

public record PageResponse(
        List<WalletResponse> content,
        int page,
        int size,
        long totalElements,
        long totalPages) {

    public static long calculateTotalPages(long totalElements, int size) {
        return (totalElements + size - 1) / size;
    }
}