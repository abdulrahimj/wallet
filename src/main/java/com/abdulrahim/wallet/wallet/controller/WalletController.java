package com.abdulrahim.wallet.wallet.controller;

import com.abdulrahim.wallet.wallet.domain.Wallet;
import com.abdulrahim.wallet.wallet.WalletRepository;
import com.abdulrahim.wallet.wallet.dto.CreateWalletRequest;
import com.abdulrahim.wallet.wallet.dto.WalletResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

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
}
