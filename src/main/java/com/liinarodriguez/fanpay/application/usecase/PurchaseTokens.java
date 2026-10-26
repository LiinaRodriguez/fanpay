package com.liinarodriguez.fanpay.application.usecase;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.liinarodriguez.fanpay.application.dto.BuyTokensRequest;
import com.liinarodriguez.fanpay.application.dto.TransactionResponse;
import com.liinarodriguez.fanpay.domain.exception.NotFoundException;
import com.liinarodriguez.fanpay.domain.model.Transaction;
import com.liinarodriguez.fanpay.domain.model.Wallet;
import com.liinarodriguez.fanpay.domain.repository.TransactionRepository;
import com.liinarodriguez.fanpay.application.mapper.TransactionMapper;
import com.liinarodriguez.fanpay.domain.repository.WalletRepository;
import com.liinarodriguez.fanpay.domain.service.TokenCalculator;

@Service
public class PurchaseTokens {
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;
    private final TokenCalculator tokenCalculator;

    public PurchaseTokens(WalletRepository walletRepository, TransactionRepository transactionRepository, TokenCalculator tokenCalculator) {
        this.walletRepository = walletRepository;
        this.transactionRepository = transactionRepository;
        this.tokenCalculator = tokenCalculator;
    }

    @Transactional
    public TransactionResponse execute(BuyTokensRequest request) {
        Wallet wallet = walletRepository.findByUserId(request.getUserId())
                .orElseThrow(() -> new NotFoundException("Wallet not found"));

        
        BigDecimal tokensToAdd = tokenCalculator.calculateTokens(request.getAmount());
        if (tokensToAdd.compareTo(BigDecimal.ZERO) <= 0 ) {
            throw new IllegalArgumentException("Amount too low to purchase any tokens");
        }

        wallet.addFunds(tokensToAdd);
        walletRepository.save(wallet);

        Transaction tx = new Transaction();
        tx.setWalletId(wallet.getId());
        tx.setUserId(wallet.getUserId());
        tx.setAmount(tokensToAdd);
        tx.setType(Transaction.Type.PURCHASE);
        tx.setDescription("Purchased for £" + request.getAmount().setScale(2, RoundingMode.HALF_UP));
        tx.setCreatedAt(LocalDateTime.now());
    
        tx = transactionRepository.save(tx);

        return TransactionMapper.toResponse(tx);
    }
}
