package com.ezcloud.onboarding.model;

public record UserProfile(
        Long id,
        String fullName,
        String email,
        String department,
        String role
) {
}
