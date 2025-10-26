package com.liinarodriguez.fanpay.domain.repository;

import java.util.List;

import com.liinarodriguez.fanpay.domain.model.Transaction;

public interface TransactionRepository {
    Transaction save(Transaction transaction);
    List<Transaction> findByUserId(Long userId);
}
