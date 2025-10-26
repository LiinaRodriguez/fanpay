package com.liinarodriguez.fanpay.application.mapper;

import com.liinarodriguez.fanpay.application.dto.UserRegistrationRequest;
import com.liinarodriguez.fanpay.application.dto.UserResponse;
import com.liinarodriguez.fanpay.domain.model.User;

public class UserMapper {
    public static User toDomain(UserRegistrationRequest request) {
        User user = new User();
        user.setName(request.getName());
        user.setLastname(request.getLastname());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setDateOfBirth(request.getDateOfBirth());
        user.setCountry(request.getCountry());
        user.setCity(request.getCity());
        user.setAddress(request.getAddress());
        return user;
    }

    public static UserResponse toResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setLastname(user.getLastname());
        response.setEmail(user.getEmail());
        response.setReferralCode(user.getReferralCode());
        return response;
    }
}
