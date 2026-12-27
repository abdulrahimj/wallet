package com.abdulrahim.wallet.wallet;

import com.abdulrahim.wallet.wallet.domain.Wallet;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class WalletRepository {

    private final JdbcClient jdbcClient;

    public WalletRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public Wallet create(UUID ownerId) {
        return jdbcClient.sql("INSERT INTO wallet (owner_id) VALUES (:ownerId) RETURNING id, owner_id, balance")
                .param("ownerId", ownerId)
                .query(Wallet.class)
                .single();
    }

    public Optional<Wallet> findById(UUID id) {
        return jdbcClient.sql("SELECT id, owner_id, balance FROM wallet WHERE id = :id")
                .param("id", id)
                .query(Wallet.class)
                .optional();
    }
}
