package com.ezcloud.onboarding.model;

import java.time.LocalDate;

public record EmployeeOnboardingSchedule(
        Long id,
        Long userId,
        String planName,
        LocalDate startDate,
        LocalDate endDate,
        String mentorName,
        String status
) {
}
