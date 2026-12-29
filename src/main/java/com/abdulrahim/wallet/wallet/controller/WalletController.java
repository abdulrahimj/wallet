package com.abdulrahim.wallet.wallet.controller;

import com.abdulrahim.wallet.wallet.dto.PageResponse;
import com.abdulrahim.wallet.wallet.dto.CreateWalletRequest;
import com.abdulrahim.wallet.wallet.dto.WalletResponse;
import com.abdulrahim.wallet.wallet.service.WalletService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@RestController
@RequestMapping("/api/wallets")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WalletResponse create(@Valid @RequestBody CreateWalletRequest request) {
        return walletService.create(request.ownerId());
    }

    @GetMapping("/{id}")
    public WalletResponse view(@PathVariable UUID id) {
        return walletService.findById(id)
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

        return walletService.listPage(page, size);
    }
}
