package com.example.rental.pricing;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// le service de tarification n'a pas pu fournir de devis (reseau ou erreur HTTP)
@ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
public class PricingUnavailableException extends RuntimeException {

    public PricingUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
