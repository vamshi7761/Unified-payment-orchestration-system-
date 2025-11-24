package com.upos.service;

import org.springframework.stereotype.Component;

@Component
public class RetryHandler {

    public String retryPayment() {
        // TODO: Implement retry logic based on gatewayConfig
        return "Paytm"; // Example fallback
    }
}