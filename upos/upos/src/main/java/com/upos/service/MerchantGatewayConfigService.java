package com.upos.service;
import com.upos.dto.MerchantGatewayConfigRequest;
import com.upos.entity.Merchant;
import com.upos.entity.MerchantGatewayConfig;
import com.upos.repository.MerchantGatewayConfigRepository;
import com.upos.repository.MerchantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MerchantGatewayConfigService {

    private final MerchantGatewayConfigRepository configRepository;
    private final MerchantRepository merchantRepository;

    public void saveOrUpdateGatewayConfig(MerchantGatewayConfigRequest request) {
        Merchant merchant = merchantRepository.findById(request.getMerchantId())
                .orElseThrow(() -> new RuntimeException("Merchant not found"));

        // Check if config exists for this merchant and gateway
        MerchantGatewayConfig config = configRepository
                .findByMerchant_IdAndGatewayName(request.getMerchantId(), request.getGatewayName())
                .orElse(MerchantGatewayConfig.builder()
                        .merchant(merchant)
                        .gatewayName(request.getGatewayName())
                        .build());

        // Update fields
        config.setPriority(request.getPriority());
        config.setEnabled(request.isEnabled());
        config.setMaxRetry(request.getMaxRetry());
        config.setTimeoutMs(request.getTimeoutMs());
        config.setSupportedPaymentTypes(request.getSupportedPaymentTypes());

        configRepository.save(config);
    }
}