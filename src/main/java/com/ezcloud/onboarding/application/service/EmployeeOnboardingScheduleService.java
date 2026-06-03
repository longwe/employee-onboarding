package com.ezcloud.onboarding.application.service;

import com.ezcloud.onboarding.application.usecase.GetEmployeeOnboardingSchedule;
import com.ezcloud.onboarding.model.EmployeeOnboardingSchedule;
import com.ezcloud.onboarding.port.EmployeeOnboardingSchedulePort;
import com.ezcloud.onboarding.port.UserProfilePort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeOnboardingScheduleService  implements GetEmployeeOnboardingSchedule {
    private final UserProfilePort userProfilePort;
    private final EmployeeOnboardingSchedulePort onboardingSchedulePort;

@Override
@Transactional(readOnly = true)
public Optional<EmployeeOnboardingSchedule> execute(String email) {
    log.debug("Fetching onboarding schedule for email: {}", email);

    var userOpt = userProfilePort.findByEmail(email);
    if (userOpt.isEmpty()) {
        log.warn("No user found for email: {} — cannot fetch schedule", email);
        return Optional.empty();
    }

    return onboardingSchedulePort.findByUserId(userOpt.get().id())
            .map(schedule -> {
                log.debug("Schedule found: {} | {} → {} | mentor: {}",
                        schedule.planName(), schedule.startDate(),
                        schedule.endDate(), schedule.mentorName());
                return schedule;
            });
}
}
