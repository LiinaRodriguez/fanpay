package com.liinarodriguez.fanpay.application.mapper;

import com.liinarodriguez.fanpay.application.dto.TransactionResponse;
import com.liinarodriguez.fanpay.domain.model.Transaction;

public class TransactionMapper {
    public static TransactionResponse toResponse(Transaction tx) {
        TransactionResponse response = new TransactionResponse();
        response.setId(tx.getId());
        response.setAmount(tx.getAmount());
        response.setType(tx.getType().name());
        
        response.setWalletId(tx.getWalletId());
        response.setDescription(tx.getDescription());
        return response;
    }
}
