package com.example.rental.pricing;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@Configuration
public class PricingClientConfig {

    @Bean
    RestClient pricingRestClient(
            RestClient.Builder builder,
            @Value("${pricing.service.base-url}") String baseUrl,
            @Value("${pricing.service.connect-timeout}") Duration connectTimeout,
            @Value("${pricing.service.read-timeout}") Duration readTimeout) {
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        // connexion TCP vers le service Python
        requestFactory.setConnectTimeout(connectTimeout);
        // attente de la reponse une fois connecte
        requestFactory.setReadTimeout(readTimeout);

        return builder
                .baseUrl(baseUrl)
                .requestFactory(requestFactory)
                .build();
    }
}
