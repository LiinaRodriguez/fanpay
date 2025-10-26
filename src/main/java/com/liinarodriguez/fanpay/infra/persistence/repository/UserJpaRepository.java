package com.liinarodriguez.fanpay.infra.persistence.repository;

import com.liinarodriguez.fanpay.infra.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface  UserJpaRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByEmail(String email);
    Optional<UserEntity> findByReferralCode(String referralCode);
}
