package com.ezcloud.onboarding.application.usecase;

import com.ezcloud.onboarding.model.UserProfile;

import java.util.Optional;

public interface GetUserProfileUseCase {
    Optional<UserProfile> execute(String email);
}
