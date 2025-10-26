package com.liinarodriguez.fanpay.domain.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

import com.liinarodriguez.fanpay.domain.model.User;

public class TokenCalculator {
    private static final BigDecimal PRICE_PER_TOKEN_GBP = new BigDecimal("3.00");
     private static final int TOKEN_VALUE_UNDER_35 = 10;
    private static final int TOKEN_VALUE_OVER_35 = 5;

    public BigDecimal calculateWelcomeTokens(User user) {
        int age = java.time.Period.between(user.getDateOfBirth(), java.time.LocalDate.now()).getYears();
        return BigDecimal.valueOf(age < 35 ? TOKEN_VALUE_UNDER_35 : TOKEN_VALUE_OVER_35);
    }

    public int calculateReferralBonus() {
        return 5; // ambos reciben 5 tokens
    }

    public double calculatePriceInGBP(int tokens) {
        return tokens * 3.0; // cada token cuesta 3 libras
    }
    public double calculatePriceCOP(int tokens){
        return tokens * 15000; // Cada token cuesta 15.000COP 
    }

    public BigDecimal calculateTokens(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be more than zero");
        }
        return amount.divide(PRICE_PER_TOKEN_GBP, 0, RoundingMode.DOWN);
    }
}
