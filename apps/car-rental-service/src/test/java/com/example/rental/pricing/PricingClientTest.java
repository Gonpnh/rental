package com.example.rental.pricing;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.content;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withException;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withServiceUnavailable;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

import java.io.IOException;
import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

@DisplayName("PricingClient Tests")
class PricingClientTest {

    private static final String BASE_URL = "http://pricing.test";

    private MockRestServiceServer server;
    private PricingClient client;

    @BeforeEach
    void setUp() {
        // le faux serveur remplace la couche reseau du RestClient
        RestClient.Builder builder = RestClient.builder().baseUrl(BASE_URL);
        server = MockRestServiceServer.bindTo(builder).build();
        client = new PricingClient(builder.build());
    }

    @Test
    @DisplayName("Should POST the quote request and map the response")
    void testCreateQuote_Success() {
        server.expect(requestTo(BASE_URL + "/quotes"))
                .andExpect(method(HttpMethod.POST))
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json("{\"category\":\"economy\",\"days\":3}", true))
                .andRespond(withSuccess("""
                        {"category":"economy","days":3,"daily_rate":40.0,"total":120.0,"currency":"EUR"}
                        """, MediaType.APPLICATION_JSON));

        Quote quote = client.createQuote("economy", 3);

        assertEquals("economy", quote.category());
        assertEquals(3, quote.days());
        assertEquals(new BigDecimal("40.0"), quote.dailyRate());
        assertEquals(new BigDecimal("120.0"), quote.total());
        assertEquals("EUR", quote.currency());
        server.verify();
    }

    @Test
    @DisplayName("Should throw PricingUnavailableException when the service answers 503")
    void testCreateQuote_ServiceUnavailable() {
        server.expect(requestTo(BASE_URL + "/quotes"))
                .andRespond(withServiceUnavailable());

        assertThrows(PricingUnavailableException.class, () -> client.createQuote("economy", 3));
        server.verify();
    }

    @Test
    @DisplayName("Should throw PricingUnavailableException on network error")
    void testCreateQuote_NetworkError() {
        server.expect(requestTo(BASE_URL + "/quotes"))
                .andRespond(withException(new IOException("connection reset")));

        assertThrows(PricingUnavailableException.class, () -> client.createQuote("economy", 3));
        server.verify();
    }
}
