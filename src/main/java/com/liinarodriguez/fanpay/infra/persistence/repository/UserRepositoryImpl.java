package com.liinarodriguez.fanpay.infra.persistence.repository;

import com.liinarodriguez.fanpay.domain.model.User;
import com.liinarodriguez.fanpay.domain.repository.UserRepository;
import com.liinarodriguez.fanpay.infra.persistence.entity.UserEntity;
import com.liinarodriguez.fanpay.infra.persistence.mapper.UserMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public class UserRepositoryImpl implements UserRepository {
         private final UserJpaRepository jpaRepository;

    public UserRepositoryImpl(UserJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public User save(User user) {
        UserEntity entity = UserMapper.toEntity(user);
        UserEntity saved = jpaRepository.save(entity);
        return UserMapper.toDomain(saved);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpaRepository.findByEmail(email).map(UserMapper::toDomain);
    }

    @Override
    public Optional<User> findById(Long id) {
        return jpaRepository.findById(id).map(UserMapper::toDomain);
    }

    @Override
    public List<User> findAll(){
        return jpaRepository.findAll()
        .stream()
        .map(UserMapper::toDomain)
        .toList();
    }

    @Override
    public Optional<User> findByReferralCode(String referralCode){
        return jpaRepository.findByReferralCode(referralCode).map(UserMapper::toDomain);
    }
}
