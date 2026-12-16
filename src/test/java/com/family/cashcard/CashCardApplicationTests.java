package com.family.cashcard;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class CashCardApplicationTests {

    @Autowired
    RestTestClient restTestClient;

    @Test
    void shouldReturnACashCardWhenDataIsSaved() {
        restTestClient.get()
                .uri("/cashcards/99")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.id")
                .isEqualTo(99)
                .jsonPath("$.amount")
                .isEqualTo(123.45);
    }
    @Test
    void shouldNotReturnACashCardWithAnUnknownId() {
        restTestClient.get()
                .uri("/cashcards/1000")
                .exchange()
                .expectStatus().isNotFound()
                .expectBody().isEmpty();
    }
}