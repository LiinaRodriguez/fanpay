package com.liinarodriguez.fanpay.application.usecase;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.liinarodriguez.fanpay.application.dto.UserLoginRequest;
import com.liinarodriguez.fanpay.application.dto.UserResponse;
import com.liinarodriguez.fanpay.application.mapper.UserMapper;
import com.liinarodriguez.fanpay.domain.repository.UserRepository;
import com.liinarodriguez.fanpay.domain.model.User;

@Service
public class LoginUser {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    

    public LoginUser(UserRepository userRepository){
        this.userRepository = userRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public UserResponse execute(UserLoginRequest request){
        User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        
        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new IllegalArgumentException("Password does not match");
        }
        
        return UserMapper.toResponse(user);
    }



}
