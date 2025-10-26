package com.liinarodriguez.fanpay.infra.persistence.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.liinarodriguez.fanpay.infra.persistence.entity.WalletEntity;


public interface WalletJpaRepository extends JpaRepository<WalletEntity, Long> {
    Optional<WalletEntity> findByUserId(Long userId);
}
