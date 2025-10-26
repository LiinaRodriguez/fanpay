package com.liinarodriguez.fanpay.application.dto;

import java.math.BigDecimal;
import com.liinarodriguez.fanpay.domain.model.Transaction;

import lombok.Data;

@Data
public abstract class TransactionRequest {
    private Long userId;
    private Long walletId;
    private BigDecimal amount;

    public abstract Transaction.Type getType();
}
