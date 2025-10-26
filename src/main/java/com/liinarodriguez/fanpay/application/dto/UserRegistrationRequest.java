package com.liinarodriguez.fanpay.application.dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class UserRegistrationRequest {
    private String name;
    private String lastname;
    private String email;
    private String password;
    private LocalDate dateOfBirth;
    private String country;
    private String city;
    private String address;
    private String Code;
}
