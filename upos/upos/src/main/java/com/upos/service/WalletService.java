package com.upos.service;

import com.upos.entity.User;
import com.upos.entity.Wallet;
import com.upos.entity.Transaction;
import com.upos.repository.UserRepository;
import com.upos.repository.WalletRepository;
import com.upos.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepo;

    @Autowired
    private TransactionRepository transactionRepo;

    @Autowired
    private UserRepository userRepository;

    /** Create a new wallet for a user */
    public Wallet createWallet(Long userId) {
        Wallet wallet = new Wallet();
        wallet.setBalance((double) 0);
        wallet.setCurrency("INR");
        Optional<User> user = userRepository.findById(userId);
        user.ifPresent(wallet::setUser);
        walletRepo.save(wallet);
        return wallet;
    }

    /** Credit amount to wallet */
    @Transactional
    public void credit(Long walletId, Double amount) {
        Wallet wallet = walletRepo.findById(walletId).orElseThrow(() -> new RuntimeException("Wallet not found"));
        wallet.setBalance(wallet.getBalance()+amount);
        walletRepo.save(wallet);
    }

    /** Debit amount from wallet */
    @Transactional
    public void debit(Long walletId, Double amount) {
        Wallet wallet = walletRepo.findById(walletId).orElseThrow(() -> new RuntimeException("Wallet not found"));
        if (wallet.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }
        wallet.setBalance(wallet.getBalance()-amount);
        walletRepo.save(wallet);
    }


    /** Get wallet balance */
    public Double getBalance(Long walletId) {
        Wallet wallet = walletRepo.findById(walletId).orElseThrow(() -> new RuntimeException("Wallet not found"));
        return wallet.getBalance();
    }
}
