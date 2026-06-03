package com.ezcloud.onboarding.presentation.dto.request;

import jakarta.validation.constraints.NotBlank;

public record AgentChatRequest(
        @NotBlank(message = "Message must not be blank") String message

) {
}
