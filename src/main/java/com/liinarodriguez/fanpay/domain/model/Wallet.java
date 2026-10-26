package com.liinarodriguez.fanpay.domain.model;
import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Wallet {
    private Long id;
    private Long userId;
    private BigDecimal balance;


    public void addFunds(BigDecimal amount){
        this.balance = this.balance.add(amount);
    }

    public void deductFunds(BigDecimal amount){
        if(this.balance.compareTo(amount) < 0){
            throw new IllegalArgumentException("Insufficient funds");
        }
        this.balance = this.balance.subtract(amount);
    }
}