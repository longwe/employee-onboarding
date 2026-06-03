package com.ezcloud.onboarding.application.service;

import com.ezcloud.onboarding.application.usecase.GetUserProfileUseCase;
import com.ezcloud.onboarding.model.UserProfile;
import com.ezcloud.onboarding.port.UserProfilePort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserProfileService implements GetUserProfileUseCase {

    private final UserProfilePort userProfilePort;

    @Override
    @Transactional(readOnly = true)
    public Optional<UserProfile> execute(String email) {
        log.debug("Fetching user profile for email: {}", email);

        if (email == null || email.isBlank()) {
            log.warn("execute called with null or blank email — returning empty");
            return Optional.empty();
        }

        var normalizedEmail = email.strip().toLowerCase();
        var result = userProfilePort.findByEmail(normalizedEmail);

        result.ifPresentOrElse(
                profile -> log.debug("Profile found: id={} | name={} | department={} | role={}",
                        profile.id(), profile.fullName(), profile.department(), profile.role()),
                () -> log.warn("No user profile found for email: {}", normalizedEmail)
        );

        return result;
    }
}
