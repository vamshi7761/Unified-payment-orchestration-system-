package com.upos.repository;

import com.upos.entity.MerchantGatewayConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;


import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface MerchantGatewayConfigRepository extends JpaRepository<MerchantGatewayConfig, Long> {

    @Query(value = "SELECT * FROM merchant_gateway_config WHERE merchant_id = :merchantId ORDER BY priority ASC", nativeQuery = true)
    List<MerchantGatewayConfig> findConfigsByMerchantId(@Param("merchantId") Long merchantId);

    Optional<MerchantGatewayConfig> findByMerchant_IdAndGatewayName(Long merchantId, String gatewayName);
}
