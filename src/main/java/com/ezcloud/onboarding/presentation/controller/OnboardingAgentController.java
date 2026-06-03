package com.ezcloud.onboarding.presentation.controller;

import com.ezcloud.onboarding.infrastructure.ai.agent.EmployeeOnBoardingAgent;
import com.ezcloud.onboarding.presentation.dto.request.AgentChatRequest;
import com.ezcloud.onboarding.presentation.dto.response.AgentChatResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/agent")
@RequiredArgsConstructor
public class OnboardingAgentController {

    private final EmployeeOnBoardingAgent employeeOnBoardingAgent;

    @PostMapping("/chat")
    public ResponseEntity<AgentChatResponse> chat(
            @Valid @RequestBody AgentChatRequest request, HttpSession httpSession) {

        /*
         * DEMO: session ID is derived from the HTTP session (server-owned).
         * Each Postman/browser session gets its own isolated conversation history.
         *
         * PRODUCTION: replace with the authenticated user's identity from JWT —
         * never trust a sessionId coming from the request body.
         *
         * String sessionId = SecurityContextHolder.getContext()
         *         .getAuthentication().getName(); // e.g. user email
         */
        var sessionId = httpSession.getId();
        log.info("[REST] Incoming agent request — session: {}", sessionId);
        var agentResponse = employeeOnBoardingAgent.chat(request.message(), sessionId);
        return ResponseEntity.ok(AgentChatResponse.of(sessionId, agentResponse));
    }
}
