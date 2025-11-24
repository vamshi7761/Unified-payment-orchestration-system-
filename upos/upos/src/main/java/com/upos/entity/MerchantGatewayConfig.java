package com.upos.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "merchant_gateway_config")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MerchantGatewayConfig {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "merchant_id")
    private Merchant merchant;
    private String gatewayName; // Razorpay, Paytm, Stripe, PayPal
    private int priority;
    private boolean enabled;
    private int maxRetry;
    private int timeoutMs;
    private String supportedPaymentTypes; // e.g., "UPI,CREDIT_CARD"
}
