package com.liinarodriguez.fanpay.application.usecase;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.liinarodriguez.fanpay.application.dto.UserLoginRequest;
import com.liinarodriguez.fanpay.application.dto.UserResponse;
import com.liinarodriguez.fanpay.application.mapper.UserMapper;
import com.liinarodriguez.fanpay.domain.exception.InvalidCredentialsException;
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
        // Same error for unknown email and wrong password, so callers can't probe which emails exist
        User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(InvalidCredentialsException::new);


        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new InvalidCredentialsException();
        }
        
        return UserMapper.toResponse(user);
    }



}
