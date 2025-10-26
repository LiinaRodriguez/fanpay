package com.liinarodriguez.fanpay.domain.model;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class User {
    private Long id;
    private String Name;
    private String lastname;
    private LocalDate dateOfBirth;
    private String email;
    private String password;
    private String country;
    private String city;
    private String address;
    private boolean is2FaEnable;
    private String referralCode;
    private Long referredBy;
    private String Secret2FA;
}