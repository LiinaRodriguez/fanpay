package com.liinarodriguez.fanpay.domain.repository;
import java.util.Optional;

import com.liinarodriguez.fanpay.domain.model.User;

import java.util.List;


public interface UserRepository {
    User save(User user);
    Optional<User> findById(Long id);
    Optional<User> findByEmail(String email);
    Optional<User> findByReferralCode(String referralCode);
    List<User> findAll();
}
