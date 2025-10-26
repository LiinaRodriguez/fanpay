package com.liinarodriguez.fanpay.application.dto;

import lombok.Data;

@Data
public class UserResponse {
    private Long id;
    private String name;
    private String lastname;
    private String email;
    private String referralCode;
}
