package com.upos.dto;

import lombok.Data;

@Data
public class MerchantGatewayConfigRequest {
    private Long merchantId;
    private String gatewayName;
    private int priority;
    private boolean enabled;
    private int maxRetry;
    private int timeoutMs;
    private String supportedPaymentTypes; // e.g., "UPI,CREDIT_CARD"
}
