package com.ezcloud.onboarding.infrastructure.ai.agent;


import com.ezcloud.onboarding.infrastructure.ai.tool.GetEmployeeOnboardingScheduleTool;
import com.ezcloud.onboarding.infrastructure.ai.tool.GetUserProfileTool;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class EmployeeOnBoardingAgent {

    private static final String SYSTEM_PROMPT = """
            You are an Onboarding Assistant for a software company.
            You help HR managers and team leads retrieve employee onboarding information.

            You have access to two tools:
            - getUserProfile: retrieves an employee's full name, email, department, and role.
            - getOnboardingSchedule: retrieves an employee's onboarding plan, dates, mentor, and status.

            STRICT OUTPUT RULES — follow these exactly, no exceptions:
            1. Call the relevant tool(s) first. Never answer from memory or assumptions.
            2. After receiving tool results, copy every field verbatim into your response. Do NOT paraphrase, summarise, or omit any field.
            3. Format the response as a labelled list, one field per line, for example:
               - Full Name: <value>
               - Email: <value>
               - Department: <value>
               - Role: <value>
            4. If the tool returns no data, respond with: "No record found for <email>. Please verify the email address."
            5. Do NOT write phrases like "retrieved successfully", "here is a summary", or "the profile shows". Output the data directly.
            6. Always ask for the employee's email if it is not provided.
            """;

    private final ChatClient chatClient;
    private final GetUserProfileTool getUserProfileTool;
    private final GetEmployeeOnboardingScheduleTool getEmployeeOnboardingScheduleTool;

    /**
     * ⚠️ IN-MEMORY — demo/dev only. Production: swap InMemoryChatMemoryRepository
     * for: - JDBC/PostgreSQL → spring-ai-model-chat-memory-repository-jdbc - Redis
     * → spring-ai-model-chat-memory-repository-redis Only this field changes — all
     * other layers are unaffected.
     */
    private final MessageChatMemoryAdvisor memoryAdvisor = MessageChatMemoryAdvisor.builder(MessageWindowChatMemory
            .builder().chatMemoryRepository(new InMemoryChatMemoryRepository()).maxMessages(20).build()).build();

    public String chat(String userMessage, String sessionId) {
        log.info("[AGENT] Processing — session: {} | message: {}", sessionId, userMessage);

        var response = chatClient.prompt().system(SYSTEM_PROMPT).user(userMessage)
                .advisors(advisor -> advisor.param(ChatMemory.CONVERSATION_ID, sessionId)).advisors(memoryAdvisor)
                .tools(getUserProfileTool, getEmployeeOnboardingScheduleTool).call().content();

        log.info("[AGENT] Response ready — session: {}", sessionId);
        return response;
    }
}
