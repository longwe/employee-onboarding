package com.ezcloud.onboarding.infrastructure.persistence.adapter;

import com.ezcloud.onboarding.infrastructure.persistence.entity.UserEntity;
import com.ezcloud.onboarding.infrastructure.persistence.repository.UserJpaRepository;
import com.ezcloud.onboarding.model.UserProfile;
import com.ezcloud.onboarding.port.UserProfilePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserProfileAdapter implements UserProfilePort {

    private final UserJpaRepository userJpaRepository;

    @Override
    public Optional<UserProfile> findByEmail(String email) {
        return userJpaRepository.findByEmail(email).map(this::toDomain);
    }

    private UserProfile toDomain(UserEntity  userEntity) {
        return new UserProfile(userEntity.getId(), userEntity.getFullName(), userEntity.getEmail(),
                userEntity.getDepartment(), userEntity.getRole());
    }
}