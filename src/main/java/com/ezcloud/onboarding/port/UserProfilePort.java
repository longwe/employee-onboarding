package com.ezcloud.onboarding.port;

import com.ezcloud.onboarding.model.UserProfile;
import java.util.Optional;

public interface UserProfilePort {
    Optional<UserProfile> findByEmail(String email);
}
