package com.liinarodriguez.fanpay.infra.persistence.mapper;

import com.liinarodriguez.fanpay.domain.model.Wallet;
import com.liinarodriguez.fanpay.infra.persistence.entity.WalletEntity;

public class WalletMapper {
    public static WalletEntity toEntity(Wallet wallet) {
        WalletEntity entity = new WalletEntity();
        entity.setId(wallet.getId());
        entity.setUserId(wallet.getUserId());
        entity.setBalance(wallet.getBalance());
        return entity;
    }

    public static Wallet toDomain(WalletEntity entity) {
        return new Wallet(
            entity.getId(),
            entity.getUserId(),
            entity.getBalance()
        );
    }
}
