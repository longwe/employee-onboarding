package com.ezcloud.onboarding.infrastructure.persistence.adapter;

import com.ezcloud.onboarding.infrastructure.persistence.entity.EmployeeOnboardingScheduleEntity;
import com.ezcloud.onboarding.infrastructure.persistence.repository.EmployeeOnboardingScheduleJpaRepository;
import com.ezcloud.onboarding.model.EmployeeOnboardingSchedule;
import com.ezcloud.onboarding.port.EmployeeOnboardingSchedulePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class EmployeeOnboardingScheduleAdapter  implements EmployeeOnboardingSchedulePort{
    private final EmployeeOnboardingScheduleJpaRepository employeeOnboardingScheduleJpaRepository;
    @Override
    public Optional<EmployeeOnboardingSchedule> findByUserId(Long userId) {
        return employeeOnboardingScheduleJpaRepository.findByUserId(userId).map(this::toDomain);
    }

    private EmployeeOnboardingSchedule toDomain(EmployeeOnboardingScheduleEntity employeeOnboardingScheduleEntity) {
        return new EmployeeOnboardingSchedule(employeeOnboardingScheduleEntity.getId(), employeeOnboardingScheduleEntity.getUserId(), employeeOnboardingScheduleEntity.getPlanName(),
                employeeOnboardingScheduleEntity.getStartDate(), employeeOnboardingScheduleEntity.getEndDate(), employeeOnboardingScheduleEntity.getMentorName(), employeeOnboardingScheduleEntity.getStatus());
    }
}
