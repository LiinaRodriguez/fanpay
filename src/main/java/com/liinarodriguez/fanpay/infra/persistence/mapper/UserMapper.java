package com.liinarodriguez.fanpay.infra.persistence.mapper;
import com.liinarodriguez.fanpay.domain.model.User;
import com.liinarodriguez.fanpay.infra.persistence.entity.UserEntity;

public class UserMapper {
    public static UserEntity toEntity(User user) {
        UserEntity entity = new UserEntity();
        entity.setId(user.getId());
        entity.setName(user.getName());
        entity.setLastname(user.getLastname());
        entity.setDateOfBirth(user.getDateOfBirth());
        entity.setEmail(user.getEmail());
        entity.setPassword(user.getPassword());
        entity.setCountry(user.getCountry());
        entity.setCity(user.getCity());
        entity.setAddress(user.getAddress());
        entity.set2FaEnable(user.is2FaEnable());
        entity.setReferralCode(user.getReferralCode());
        entity.setReferredBy(user.getReferredBy());
        entity.setSecret2FA(user.getSecret2FA());
        return entity;
    }

    public static User toDomain(UserEntity entity) {
        return new User(
            entity.getId(),
            entity.getName(),
            entity.getLastname(),
            entity.getDateOfBirth(),
            entity.getEmail(),
            entity.getPassword(),
            entity.getCountry(),
            entity.getCity(),
            entity.getAddress(),
            entity.is2FaEnable(),
            entity.getReferralCode(),
            entity.getReferredBy(),
            entity.getSecret2FA()
        );
    }
}
