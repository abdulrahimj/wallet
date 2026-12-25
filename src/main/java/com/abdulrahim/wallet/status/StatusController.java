package com.abdulrahim.wallet.status;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
public class StatusController {

    private final JdbcClient jdbcClient;

    public StatusController(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @GetMapping("/status")
    public String status(){
        return "Wallet service is running";
    }

    @GetMapping("/status/database")
    public String database() {
        return jdbcClient.sql("SELECT current_database()")
                .query(String.class)
                .single();
    }
}




