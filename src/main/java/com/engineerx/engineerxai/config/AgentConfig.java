package com.engineerx.engineerxai.config;

import com.engineerx.engineerxai.agent.CodeReviewerAgent;
import com.engineerx.engineerxai.agent.InterviewCoachAgent;
import com.engineerx.engineerxai.agent.JavaExpertAgent;
import com.engineerx.engineerxai.agent.SystemDesignAgent;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Builds the runtime proxy implementation for each agent interface using
 * LangChain4j's AiServices builder. Each agent shares the same underlying
 * Gemini model and the same memory provider, but LangChain4j keeps their
 * conversations separate because each controller passes its own sessionId.
 */
@Configuration
public class AgentConfig {

    @Bean
    public JavaExpertAgent javaExpertAgent(ChatModel chatModel,
                                            ChatMemoryProvider chatMemoryProvider) {
        return AiServices.builder(JavaExpertAgent.class)
                .chatModel(chatModel)
                .chatMemoryProvider(chatMemoryProvider)
                .build();
    }

    @Bean
    public CodeReviewerAgent codeReviewerAgent(ChatModel chatModel,
                                                ChatMemoryProvider chatMemoryProvider) {
        return AiServices.builder(CodeReviewerAgent.class)
                .chatModel(chatModel)
                .chatMemoryProvider(chatMemoryProvider)
                .build();
    }

    @Bean
    public SystemDesignAgent systemDesignAgent(ChatModel chatModel,
                                                ChatMemoryProvider chatMemoryProvider) {
        return AiServices.builder(SystemDesignAgent.class)
                .chatModel(chatModel)
                .chatMemoryProvider(chatMemoryProvider)
                .build();
    }

    @Bean
    public InterviewCoachAgent interviewCoachAgent(ChatModel chatModel,
                                                    ChatMemoryProvider chatMemoryProvider) {
        return AiServices.builder(InterviewCoachAgent.class)
                .chatModel(chatModel)
                .chatMemoryProvider(chatMemoryProvider)
                .build();
    }
}
