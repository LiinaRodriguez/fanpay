package com.liinarodriguez.fanpay.domain.model;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction{

    public enum Type {
        PURCHASE, GIFT, BONUS, REFERRAL
    }

    private Long id;
    private Long walletId;
    private Type type;
    private BigDecimal amount;
    
    private String description;
    private Long userId;
    private LocalDateTime createdAt;
}