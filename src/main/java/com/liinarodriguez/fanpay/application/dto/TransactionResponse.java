package com.liinarodriguez.fanpay.application.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class TransactionResponse {
    private Long id;
    private Long walletId;
    private String type;
    private BigDecimal amount;
    
    private String description;
}
