package com.ezcloud.onboarding.application.service;

import com.ezcloud.onboarding.application.usecase.GetEmployeeOnboardingSchedule;
import com.ezcloud.onboarding.model.EmployeeOnboardingSchedule;
import com.ezcloud.onboarding.port.EmployeeOnboardingSchedulePort;
import com.ezcloud.onboarding.port.UserProfilePort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeOnboardingScheduleService  implements GetEmployeeOnboardingSchedule {
    private final UserProfilePort userProfilePort;
    private final EmployeeOnboardingSchedulePort onboardingSchedulePort;
    @Override
    public Optional<EmployeeOnboardingSchedule> execute(String email) {
        return null;
    }
}
