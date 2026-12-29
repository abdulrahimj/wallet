package com.abdulrahim.wallet.wallet.service;

import com.abdulrahim.wallet.wallet.dto.PageResponse;
import com.abdulrahim.wallet.wallet.dto.WalletResponse;
import com.abdulrahim.wallet.wallet.repository.WalletRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class WalletService {

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    public PageResponse listPage(int page, int size) {

        List<WalletResponse> content = walletRepository.findPage(page, size)
                .stream()
                .map(WalletResponse::from)
                .toList();

        long totalElements = walletRepository.count();
        long totalPages = PageResponse.calculateTotalPages(totalElements, size);

        return new PageResponse(content, page, size, totalElements, totalPages);
    }

    public WalletResponse create(UUID ownerId) {
        return WalletResponse.from(walletRepository.create(ownerId));
    }

    public Optional<WalletResponse> findById(UUID id) {
        return walletRepository.findById(id)
                .map(WalletResponse::from);
    }
}
