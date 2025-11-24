package com.upos.controller;

import com.upos.dto.MerchantGatewayConfigRequest;
import com.upos.service.MerchantGatewayConfigService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/gateway-config")
@RequiredArgsConstructor
public class MerchantGatewayConfigController {

    private final MerchantGatewayConfigService configService;

    @PostMapping
    public ResponseEntity<String> addGatewayConfig(@RequestBody MerchantGatewayConfigRequest request) {
        configService.saveOrUpdateGatewayConfig(request);
        return ResponseEntity.ok("Gateway configuration added successfully");
    }
}

