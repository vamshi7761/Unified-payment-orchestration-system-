package com.upos.gateway;

import com.upos.dto.PaymentRequest;
import com.upos.dto.PaymentResponse;
import com.upos.entity.Merchant;
import com.upos.entity.Wallet;
import com.upos.repository.MerchantRepository;
import com.upos.repository.WalletRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class StripeAdapter implements GatewayAdapter {

    private final MerchantRepository merchantRepository;
    private final WalletRepository walletRepository;

    public StripeAdapter(MerchantRepository merchantRepository, WalletRepository walletRepository) {
        this.merchantRepository = merchantRepository;
        this.walletRepository = walletRepository;
    }

    @Override
    public PaymentResponse processPayment(PaymentRequest request) {
        System.out.println("Processing payment via Stripe...");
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

        if(fromWallet.get().getBalance() < request.getAmount())
        {
            return PaymentResponse.builder()
                    .transactionId("PAYPAL-" + System.currentTimeMillis())
                    .status("REJECTED")
                    .gatewayUsed("PayPal")
                    .message("Payment rejected due to insufficient Balance")
                    .build();
        }
        fromWallet.get().setBalance(fromWallet.get().getBalance()- request.getAmount());
        toWallet.get().setBalance(toWallet.get().getBalance()+ request.getAmount());
        walletRepository.save(fromWallet.get());
        walletRepository.save(toWallet.get());

        return PaymentResponse.builder()
                .transactionId("STRIPE-" + System.currentTimeMillis())
                .status("SUCCESS")
                .gatewayUsed("Stripe")
                .message("Payment processed successfully via Stripe")
                .build();
    }
}