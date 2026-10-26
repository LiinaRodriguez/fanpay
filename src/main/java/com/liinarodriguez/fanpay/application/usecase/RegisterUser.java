package com.liinarodriguez.fanpay.application.usecase;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.liinarodriguez.fanpay.application.dto.UserRegistrationRequest;
import com.liinarodriguez.fanpay.application.dto.UserResponse;
import com.liinarodriguez.fanpay.application.mapper.UserMapper;
import com.liinarodriguez.fanpay.domain.model.Transaction;
import com.liinarodriguez.fanpay.domain.model.User;
import com.liinarodriguez.fanpay.domain.model.Wallet;
import com.liinarodriguez.fanpay.domain.repository.TransactionRepository;
import com.liinarodriguez.fanpay.domain.repository.UserRepository;
import com.liinarodriguez.fanpay.domain.repository.WalletRepository;
import com.liinarodriguez.fanpay.domain.service.TokenCalculator;
import java.util.UUID;

@Service
public class RegisterUser {
    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;
    private final TokenCalculator tokenCalculator;
    private final BCryptPasswordEncoder passwordEncoder;

    public RegisterUser(UserRepository userRepository, WalletRepository walletRepository, 
                        TransactionRepository transactionRepository, TokenCalculator tokenCalculator) {
        this.userRepository = userRepository;
        this.walletRepository = walletRepository;
        this.transactionRepository = transactionRepository;
        this.tokenCalculator = tokenCalculator;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    @Transactional
    public UserResponse execute(UserRegistrationRequest request) {
        User user = UserMapper.toDomain(request);
        String hashedPassword = passwordEncoder.encode(user.getPassword());

        // Validate referrals
        Long referredById = null;

        if (request.getCode() != null && !request.getCode().isEmpty()) {
            referredById = userRepository.findByReferralCode(request.getCode())
                .map(User::getId)
                .orElse(null);
        }


        user.setReferredBy(referredById);
        user.setReferralCode(generateReferralCode());
        user.setPassword(hashedPassword);
        user = userRepository.save(user);

        BigDecimal welcomeTokens = tokenCalculator.calculateWelcomeTokens(user);
 
        Wallet wallet = new Wallet();
        wallet.setUserId(user.getId());
        wallet.setBalance(welcomeTokens);

        Wallet savedWallet = walletRepository.save(wallet);
        registerWelcomeBonusTransaction(user.getId(), savedWallet.getId(), welcomeTokens);

        return UserMapper.toResponse(user);
    }

    private void registerWelcomeBonusTransaction(Long userId, Long walletId, BigDecimal amount) {
        Transaction welcomeTransaction = new Transaction();
        welcomeTransaction.setUserId(userId);
        welcomeTransaction.setAmount(amount);
        welcomeTransaction.setType(Transaction.Type.BONUS);
        welcomeTransaction.setDescription("Welcome Bonus");
        welcomeTransaction.setWalletId(walletId);
        welcomeTransaction.setCreatedAt(LocalDateTime.now());
        transactionRepository.save(welcomeTransaction);
    }

    private String generateReferralCode(){
        return UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}