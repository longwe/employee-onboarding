package com.ezcloud.onboarding.infrastructure.persistence.repository;

import com.ezcloud.onboarding.infrastructure.persistence.entity.EmployeeOnboardingScheduleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployeeOnboardingScheduleJpaRepository extends JpaRepository<EmployeeOnboardingScheduleEntity, Long> {
    Optional<EmployeeOnboardingScheduleEntity> findByUserId(Long userId);
}
