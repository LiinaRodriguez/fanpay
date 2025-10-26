package com.liinarodriguez.fanpay.application.usecase;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.liinarodriguez.fanpay.application.dto.GiftTokensRequest;
import com.liinarodriguez.fanpay.application.dto.TransactionResponse;
import com.liinarodriguez.fanpay.application.mapper.TransactionMapper;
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

    public TransactionResponse execute(GiftTokensRequest request){
        Wallet senderWallet = walletRepository.findByUserId(request.getUserId())
            .orElseThrow(() -> new RuntimeException("User wallet not found"));
        
        
         Wallet receiverWallet = walletRepository.findByUserId(request.getRecipientUserId())
            .orElseThrow(() -> new RuntimeException("User wallet not found"));
        
        senderWallet.deductFunds(request.getAmount());
        receiverWallet.addFunds(request.getAmount());
        
        walletRepository.save(senderWallet);
        walletRepository.save(receiverWallet);

        Transaction tx = new Transaction();
        tx.setWalletId(receiverWallet.getId());
        tx.setAmount(request.getAmount());
        tx.setType(Transaction.Type.GIFT);
        tx.setDescription(request.getMessage());
        tx.setCreatedAt(LocalDateTime.now());

        tx = transactionRepository.save(tx);

        return TransactionMapper.toResponse(tx);
    }
}
