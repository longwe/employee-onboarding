package com.ezcloud.onboarding.infrastructure.ai.tool;

import com.ezcloud.onboarding.application.usecase.GetEmployeeOnboardingSchedule;
import com.ezcloud.onboarding.model.EmployeeOnboardingSchedule;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class GetEmployeeOnboardingScheduleTool {
    private final GetEmployeeOnboardingSchedule getEmployeeOnboardingSchedule;

    @Tool(name = "getEmployeeOnboardingSchedule", description = """
            Retrieves an employee's onboarding schedule including plan name,
            start date, end date, assigned mentor, and current status.
            Use when the user asks about onboarding timelines, plans,
            mentors, or schedule details.
            Requires the employee's email address as input.
            """)
    public String getEmployeeOnboardingSchedule(
            @ToolParam(description = "The employee's email address") String email) {

        log.info("[TOOL INVOKED] getEmployeeOnboardingSchedule — email: {}", email);

        return getEmployeeOnboardingSchedule.execute(email)
                .map(this::formatSchedule)
                .orElse("No onboarding schedule found for email: %s. The employee may not have an assigned plan yet."
                        .formatted(email));
    }
    private String formatSchedule(EmployeeOnboardingSchedule  employeeOnboardingSchedule ) {
        return """
                Onboarding Schedule:
                - Plan        : %s
                - Start Date  : %s
                - End Date    : %s
                - Mentor      : %s
                - Status      : %s
                """.formatted(employeeOnboardingSchedule.planName(), employeeOnboardingSchedule.startDate(), employeeOnboardingSchedule.endDate(),
                employeeOnboardingSchedule.mentorName(), employeeOnboardingSchedule.status());
    }

}
