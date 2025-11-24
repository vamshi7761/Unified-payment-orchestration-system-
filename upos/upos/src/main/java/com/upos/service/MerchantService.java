package com.upos.service;

import com.upos.dto.MerchantRequest;
import com.upos.dto.MerchantResponse;
import com.upos.entity.Merchant;
import com.upos.repository.MerchantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MerchantService {

    private final MerchantRepository merchantRepository;


    public MerchantResponse registerMerchant(MerchantRequest request) {
        String apiKey = "API-" + System.currentTimeMillis(); // Generate dummy API key
        Merchant merchant = Merchant.builder()
                .name(request.getName())
                .email(request.getEmail())
                .apiKey(apiKey)
                .build();
        merchantRepository.save(merchant);

        return MerchantResponse.builder()
                .id(merchant.getId())
                .name(merchant.getName())
                .email(merchant.getEmail())
                .apiKey(apiKey)
                .build();
    }
}
