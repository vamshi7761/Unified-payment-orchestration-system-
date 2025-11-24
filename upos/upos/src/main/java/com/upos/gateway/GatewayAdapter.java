package com.upos.gateway;

import com.upos.dto.PaymentRequest;
import com.upos.dto.PaymentResponse;

public interface GatewayAdapter {
    PaymentResponse processPayment(PaymentRequest request);
}