package com.liinarodriguez.fanpay.infra.persistence.repository;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.liinarodriguez.fanpay.domain.model.Wallet;
import com.liinarodriguez.fanpay.infra.persistence.mapper.WalletMapper;
import com.liinarodriguez.fanpay.domain.repository.WalletRepository;
import com.liinarodriguez.fanpay.infra.persistence.entity.WalletEntity;

@Repository
public class WalletRepositoryImpl implements WalletRepository {

    private final WalletJpaRepository jpaRepository;


    public WalletRepositoryImpl(WalletJpaRepository walletJpaRepository){
        this.jpaRepository = walletJpaRepository;
    }

    @Override
    public Wallet save(Wallet wallet){
        WalletEntity entity = WalletMapper.toEntity(wallet);
        WalletEntity saved = jpaRepository.save(entity);
        return WalletMapper.toDomain(saved);

    }

    @Override
    public Optional<Wallet> findByUserId(Long userId){
        return jpaRepository.findByUserId(userId).map(WalletMapper::toDomain);
    }
}
