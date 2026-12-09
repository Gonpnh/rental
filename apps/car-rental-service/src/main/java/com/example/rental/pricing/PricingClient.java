package com.example.rental.pricing;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class PricingClient {

    private final RestClient restClient;

    public PricingClient(RestClient pricingRestClient) {
        this.restClient = pricingRestClient;
    }

    public Quote createQuote(String category, int days) {
        return restClient.post()
                .uri("/quotes")
                .contentType(MediaType.APPLICATION_JSON)
                .body(new QuoteRequest(category, days))
                .retrieve()
                .body(Quote.class);
    }
}
