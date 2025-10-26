package com.liinarodriguez.fanpay.domain.repository;

import java.util.List;

import com.liinarodriguez.fanpay.domain.model.Referral;

public interface ReferralRepository {
    Referral save(Referral referral);
    List<Referral> findByReferrerUserId(Long userId);
}
