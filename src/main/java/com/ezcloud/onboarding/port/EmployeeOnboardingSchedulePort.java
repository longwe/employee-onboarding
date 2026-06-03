package com.ezcloud.onboarding.port;

import com.ezcloud.onboarding.model.EmployeeOnboardingSchedule;
import java.util.Optional;

public interface EmployeeOnboardingSchedulePort {
    Optional<EmployeeOnboardingSchedule> findByUserId(Long userId);
}
