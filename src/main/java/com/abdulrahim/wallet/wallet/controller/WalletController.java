package com.abdulrahim.wallet.wallet.controller;

import com.abdulrahim.wallet.wallet.dto.PageResponse;
import com.abdulrahim.wallet.wallet.repository.WalletRepository;
import com.abdulrahim.wallet.wallet.dto.CreateWalletRequest;
import com.abdulrahim.wallet.wallet.dto.WalletResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/wallets")
public class WalletController {

    private final WalletRepository walletRepository;

    public WalletController(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WalletResponse create(@Valid @RequestBody CreateWalletRequest request) {
        return WalletResponse.from(walletRepository.create(request.ownerId()));
    }

    @GetMapping("/{id}")
    public WalletResponse view(@PathVariable UUID id) {
        return walletRepository.findById(id)
                .map(WalletResponse::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    // Local testing only: exposes every wallet. Protect or remove before deployment.
    @GetMapping
    public PageResponse list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        if (page < 0 || size < 1 || size > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid page or size");
        }

        List<WalletResponse> content = walletRepository.findPage(page, size)
                .stream()
                .map(WalletResponse::from)
                .toList();

        long totalElements = walletRepository.count();
        long totalPages = (totalElements + size - 1) / size;

        return new PageResponse(content, page, size, totalElements, totalPages);
    }
}
