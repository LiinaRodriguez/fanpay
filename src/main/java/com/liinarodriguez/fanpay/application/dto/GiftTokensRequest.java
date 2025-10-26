package com.liinarodriguez.fanpay.application.dto;
import com.liinarodriguez.fanpay.domain.model.Transaction;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class GiftTokensRequest extends TransactionRequest {
    private Long recipientUserId;
    private String message;

    @Override
    public Transaction.Type getType() {
        return Transaction.Type.GIFT;
    }
    
}
