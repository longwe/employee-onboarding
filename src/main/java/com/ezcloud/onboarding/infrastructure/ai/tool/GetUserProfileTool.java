package com.ezcloud.onboarding.infrastructure.ai.tool;

import com.ezcloud.onboarding.application.usecase.GetUserProfileUseCase;
import com.ezcloud.onboarding.model.UserProfile;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class GetUserProfileTool {
    private final GetUserProfileUseCase getUserProfileUseCase;

    @Tool(name = "getUserProfile", description = """
            Retrieves an employee's full profile including full name, email,
            department, and role. Use when the user asks about an employee's
            identity, position, or contact information.
            Requires the employee's email address as input.
            """)
    public String getUserProfile(
            @ToolParam(description = "The employee's email address") String email) {

        log.info("[TOOL INVOKED] getUserProfile — email: {}", email);

        return getUserProfileUseCase.execute(email)
                .map(this::formatProfile)
                .orElse("No employee profile found for email: %s. Please verify and try again."
                        .formatted(email));
    }

    private String formatProfile(UserProfile userProfile) {
        return """
                Employee Profile:
                - Full Name  : %s
                - Email      : %s
                - Department : %s
                - Role       : %s
                """.formatted(userProfile.fullName(), userProfile.email(), userProfile.department(), userProfile.role());
    }
}
