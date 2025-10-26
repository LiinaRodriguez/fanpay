package com.liinarodriguez.fanpay.infra.persistence.repository;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.liinarodriguez.fanpay.domain.model.Transaction;
import com.liinarodriguez.fanpay.domain.repository.TransactionRepository;
import com.liinarodriguez.fanpay.infra.persistence.entity.TransactionEntity;
import com.liinarodriguez.fanpay.infra.persistence.mapper.TransactionMapper;

@Repository
public class TransactionRepositoryImpl  implements TransactionRepository{

    private final TransactionJpaRepository jpaRepository;

    public TransactionRepositoryImpl(TransactionJpaRepository transactionJpaRepository){
        this.jpaRepository = transactionJpaRepository;
    }

    @Override
    public Transaction save(Transaction transaction){
        TransactionEntity entity = TransactionMapper.toEntity(transaction);
        TransactionEntity saved = jpaRepository.save(entity);
        return TransactionMapper.toDomain(saved);
    }
    @Override
    public List<Transaction> findByUserId(Long userId){
        return jpaRepository.findByUserId(userId)
        .stream()
        .map(TransactionMapper::toDomain)
        .toList();
    }
}
