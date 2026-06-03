package com.ezcloud.onboarding.application.usecase;

import com.ezcloud.onboarding.model.EmployeeOnboardingSchedule;

import java.util.Optional;

public interface GetEmployeeOnboardingSchedule {
    Optional<EmployeeOnboardingSchedule> execute(String email);
}
