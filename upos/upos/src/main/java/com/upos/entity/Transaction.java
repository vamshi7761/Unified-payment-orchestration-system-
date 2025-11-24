package com.upos.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String paymentMethod;
    private String currency;
    private Double amount;

    @Enumerated(EnumType.STRING)
    private TransactionStatus status;

    private String gatewayUsed;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


    @Column(name = "merchant_id", nullable = false)
    private Long merchantId;

    private Long fromWallet;

    private Long toWallet;

}
