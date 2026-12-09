package com.example.rental.pricing;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
public class PricingClient {

    private final RestClient restClient;

    public PricingClient(RestClient pricingRestClient) {
        this.restClient = pricingRestClient;
    }

    public Quote createQuote(String category, int days) {
        try {
            return restClient.post()
                    .uri("/quotes")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new QuoteRequest(category, days))
                    .retrieve()
                    .body(Quote.class);
        } catch (RestClientException e) {
            // reseau (timeout, refus) ou reponse HTTP en erreur : pas de tarif par defaut
            throw new PricingUnavailableException("Pricing service unavailable", e);
        }
    }
}
