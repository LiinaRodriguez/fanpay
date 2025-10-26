package com.liinarodriguez.fanpay.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class Referral {

    private Long id;
    private Long referrerId;
    private Long referredUserId;
    
}
