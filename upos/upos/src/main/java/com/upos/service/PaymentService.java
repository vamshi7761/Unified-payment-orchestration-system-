package com.upos.service;

import com.upos.dto.PaymentRequest;
import com.upos.dto.PaymentResponse;
import com.upos.entity.Merchant;
import com.upos.entity.Transaction;
import com.upos.entity.TransactionStatus;
import com.upos.entity.Wallet;
import com.upos.repository.MerchantRepository;
import com.upos.repository.TransactionRepository;
import com.upos.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final RoutingEngine routingEngine;
    private final TransactionRepository transactionRepository;
    private final MerchantRepository merchantRepository;
    private final WalletRepository walletRepository;

    public PaymentResponse processPayment(PaymentRequest request) {
        Long toWalletId = 0L;
        if(request.getUserTo().equals("USER"))
        {
            toWalletId = walletRepository.findByUserId(request.getUserID2()).get().getId();
        }
        else
        {
            toWalletId = merchantRepository.findById(request.getUserID2()).get().getWallet().getId();
        }

        Optional<Wallet> fromWallet = walletRepository.findByUserId(request.getUserId1());
        Optional<Wallet> toWallet = walletRepository.findById(toWalletId);
        // Create initial transaction
        Transaction transaction = Transaction.builder()
                .toWallet(request.getUserID2())
                .fromWallet(request.getUserId1())
                .paymentMethod(request.getPaymentMethod())
                .currency(request.getCurrency())
                .amount(request.getAmount())
                .status(TransactionStatus.INITIATED)
                .createdAt(LocalDateTime.now())
                .build();


        transactionRepository.save(transaction);
        // Route payment using RoutingEngine
        PaymentResponse response = routingEngine.routePayment(request, transaction);

        if("REJECTED".equalsIgnoreCase(response.getStatus()))
        {
            transaction.setStatus(TransactionStatus.REJECTED);
        }
        else {
            transaction.setStatus("SUCCESS".equalsIgnoreCase(response.getStatus()) ? TransactionStatus.SUCCESS : TransactionStatus.FAILED);
        }
        // Update transaction status
        transaction.setGatewayUsed(response.getGatewayUsed());
        transaction.setUpdatedAt(LocalDateTime.now());
        transaction.setFromWallet(fromWallet.get().getId());
        transaction.setToWallet(toWallet.get().getId());

        transactionRepository.save(transaction);

        return response;
    }
}