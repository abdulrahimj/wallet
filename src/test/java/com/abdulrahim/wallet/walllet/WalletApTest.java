package com.abdulrahim.wallet.walllet;

import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class WalletApTest {

    @Autowired
    MockMvcTester mvc;

    @Test
    void refusesASecondWalletForTheSameOwner() {
        String body = """
                {"ownerId": "%s"}
                """.formatted(UUID.randomUUID());

        assertThat(mvc.post().uri("/api/wallets")
                .contentType(MediaType.APPLICATION_JSON).content(body))
                .hasStatus(HttpStatus.CREATED);

        assertThat(mvc.post().uri("/api/wallets")
                .contentType(MediaType.APPLICATION_JSON).content(body))
                .hasStatus(HttpStatus.CONFLICT);
    }
}
