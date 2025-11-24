package com.upos.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PaymentRequest {
    private Long userId1;
    private Long userID2;
    private String userTo;
    private String paymentMethod;
    private String currency;
    private Double amount;
}