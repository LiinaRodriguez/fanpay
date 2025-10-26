package com.liinarodriguez.fanpay.infra.persistence.mapper;

import com.liinarodriguez.fanpay.domain.model.Transaction;
import com.liinarodriguez.fanpay.infra.persistence.entity.TransactionEntity;

public class TransactionMapper {

    public static TransactionEntity toEntity(Transaction tx) {
        TransactionEntity entity = new TransactionEntity();

        entity.setId(tx.getId());
        entity.setWalletId(tx.getWalletId());
        entity.setType(tx.getType());
        entity.setAmount(tx.getAmount());
        
        entity.setDescription(tx.getDescription());
        entity.setUserId(tx.getUserId());
        entity.setCreatedAt(tx.getCreatedAt());
        return entity;
    }

    public static Transaction toDomain(TransactionEntity entity) {
        return new Transaction(
            entity.getId(),
            entity.getWalletId(),
            entity.getType(),
            entity.getAmount(),
           
            entity.getDescription(),
            entity.getUserId(),
            entity.getCreatedAt()
        );
    }
}
