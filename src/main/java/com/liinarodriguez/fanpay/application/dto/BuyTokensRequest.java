package com.liinarodriguez.fanpay.application.dto;

import com.liinarodriguez.fanpay.domain.model.Transaction;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class BuyTokensRequest extends TransactionRequest {
    private String paymentMethod;

    @Override
    public Transaction.Type getType(){
        return Transaction.Type.PURCHASE;
    }
}
