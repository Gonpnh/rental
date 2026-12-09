package com.example.rental.pricing;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

@DisplayName("Pricing contract Tests")
class QuoteContractTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    @DisplayName("Should serialize the request expected by POST /quotes")
    void testRequestJson() throws Exception {
        String json = mapper.writeValueAsString(new QuoteRequest("economy", 3));

        assertEquals("{\"category\":\"economy\",\"days\":3}", json);
    }

    @Test
    @DisplayName("Should map daily_rate from the pricing service response")
    void testResponseMapping() throws Exception {
        String json = """
                {"category":"economy","days":3,"daily_rate":40.0,"total":120.0,"currency":"EUR"}
                """;

        Quote quote = mapper.readValue(json, Quote.class);

        assertEquals("economy", quote.category());
        assertEquals(3, quote.days());
        assertEquals(new BigDecimal("40.0"), quote.dailyRate());
        assertEquals(new BigDecimal("120.0"), quote.total());
        assertEquals("EUR", quote.currency());
    }
}
