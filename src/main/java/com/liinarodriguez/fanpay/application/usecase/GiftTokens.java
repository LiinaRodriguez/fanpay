package com.liinarodriguez.fanpay.application.usecase;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.liinarodriguez.fanpay.application.dto.GiftTokensRequest;
import com.liinarodriguez.fanpay.application.dto.TransactionResponse;
import com.liinarodriguez.fanpay.application.mapper.TransactionMapper;
import com.liinarodriguez.fanpay.domain.exception.NotFoundException;
import com.liinarodriguez.fanpay.domain.model.Transaction;
import com.liinarodriguez.fanpay.domain.model.Wallet;
import com.liinarodriguez.fanpay.domain.repository.TransactionRepository;
import com.liinarodriguez.fanpay.domain.repository.WalletRepository;

@Service
public class GiftTokens {
    private final TransactionRepository transactionRepository;
    private final WalletRepository walletRepository;


    public GiftTokens(TransactionRepository transactionRepository,  WalletRepository walletRepository){
        this.transactionRepository = transactionRepository;
        this.walletRepository = walletRepository;
    }

    @Transactional
    public TransactionResponse execute(GiftTokensRequest request){
        if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be more than zero");
        }
        if (Objects.equals(request.getUserId(), request.getRecipientUserId())) {
            throw new IllegalArgumentException("Cannot gift tokens to yourself");
        }

        Wallet senderWallet = walletRepository.findByUserId(request.getUserId())
            .orElseThrow(() -> new NotFoundException("Sender wallet not found"));


         Wallet receiverWallet = walletRepository.findByUserId(request.getRecipientUserId())
            .orElseThrow(() -> new NotFoundException("Recipient wallet not found"));

        senderWallet.deductFunds(request.getAmount());
        receiverWallet.addFunds(request.getAmount());

        walletRepository.save(senderWallet);
        walletRepository.save(receiverWallet);

        // Sender's record is negative so each user's history adds up to their balance
        Transaction sent = buildGiftTransaction(senderWallet, request.getAmount().negate(), request.getMessage());
        sent = transactionRepository.save(sent);

        Transaction received = buildGiftTransaction(receiverWallet, request.getAmount(), request.getMessage());
        transactionRepository.save(received);

        return TransactionMapper.toResponse(sent);
    }

    private Transaction buildGiftTransaction(Wallet wallet, BigDecimal amount, String message) {
        Transaction tx = new Transaction();
        tx.setWalletId(wallet.getId());
        tx.setUserId(wallet.getUserId());
        tx.setAmount(amount);
        tx.setType(Transaction.Type.GIFT);
        tx.setDescription(message);
        tx.setCreatedAt(LocalDateTime.now());
        return tx;
    }
}
