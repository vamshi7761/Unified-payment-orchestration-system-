package com.upos.controller;

import com.upos.dto.MerchantRequest;
import com.upos.dto.MerchantResponse;
import com.upos.service.MerchantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/merchants")
@RequiredArgsConstructor
public class MerchantController {

    private final MerchantService merchantService;

    @PostMapping
    public ResponseEntity<MerchantResponse> registerMerchant(@RequestBody MerchantRequest request) {
        MerchantResponse response = merchantService.registerMerchant(request);
        return ResponseEntity.ok(response);
    }
}