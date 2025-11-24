package com.upos.service;

import com.upos.dto.PaymentRequest;
import com.upos.dto.PaymentResponse;
import com.upos.entity.MerchantGatewayConfig;
import com.upos.entity.Transaction;
import com.upos.repository.MerchantGatewayConfigRepository;
import com.upos.factory.GatewayFactory;
import com.upos.gateway.GatewayAdapter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.concurrent.*;

@Component
@RequiredArgsConstructor
public class RoutingEngine {

    private final MerchantGatewayConfigRepository configRepository;
    private final GatewayFactory gatewayFactory;

    public PaymentResponse routePayment(PaymentRequest request, Transaction transaction) {
        List<MerchantGatewayConfig> configs = configRepository.findConfigsByMerchantId(transaction.getMerchantId());

        configs = configs.stream()
                .filter(cfg -> cfg.isEnabled() && cfg.getSupportedPaymentTypes().contains(request.getPaymentMethod()))
                .collect(Collectors.toList());

        if (configs.isEmpty()) {
            return PaymentResponse.builder()
                    .status("FAILED")
                    .gatewayUsed("NONE")
                    .message("No suitable gateway found")
                    .build();
        }


        for (MerchantGatewayConfig cfg : configs) {
            GatewayAdapter adapter = gatewayFactory.getGateway(cfg.getGatewayName());
            int attempts = 0;

            while (attempts < cfg.getMaxRetry()) {
                attempts++;

                ExecutorService executor = Executors.newSingleThreadExecutor();
                Future<PaymentResponse> future = executor.submit(() -> adapter.processPayment(request));

                try {
                    PaymentResponse response = future.get(cfg.getTimeoutMs(), TimeUnit.MILLISECONDS);

                    if ("SUCCESS".equalsIgnoreCase(response.getStatus())) {
                        executor.shutdown();
                        return response;
                    }

                } catch (TimeoutException e) {
                    System.out.println("Timeout exceeded for " + cfg.getGatewayName() + " on attempt " + attempts);
                    future.cancel(true); // Cancel the task
                    break; // Go to next config immediately
                } catch (Exception e) {
                    System.out.println("Attempt " + attempts + " failed for " + cfg.getGatewayName() + ": " + e.getMessage());
                } finally {
                    executor.shutdownNow();
                }
            }
        }

        return PaymentResponse.builder()
                .status("FAILED")
                .gatewayUsed("NONE")
                .message("Payment failed after trying all gateways")
                .build();
    }
}