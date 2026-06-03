package com.ezcloud.onboarding.presentation.dto.response;

import java.time.LocalDateTime;

public record AgentChatResponse(
        String sessionId,
        String response,
        LocalDateTime timestamp
) {
    public static AgentChatResponse of(String sessionId, String response) {
        return new AgentChatResponse(sessionId, response, LocalDateTime.now());
    }
}