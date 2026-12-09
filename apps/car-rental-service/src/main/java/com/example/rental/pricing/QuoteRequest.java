package com.example.rental.pricing;

// corps de POST /quotes envoye au service de tarification
public record QuoteRequest(String category, int days) {
}
