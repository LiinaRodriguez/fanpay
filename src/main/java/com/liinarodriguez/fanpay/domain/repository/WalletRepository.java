package com.liinarodriguez.fanpay.domain.repository;

import java.util.Optional;

import com.liinarodriguez.fanpay.domain.model.Wallet;


public interface WalletRepository {
    Wallet save(Wallet wallet);
    Optional<Wallet> findByUserId(Long userId);
}
