package com.engineerx.engineerxai.config;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Wires up the Google Gemini chat model that every agent in this project
 * shares. All four agents (Java Expert, Code Reviewer, System Design,
 * Interview Coach) reuse this single bean - they differ only in their
 * system prompt and their own chat memory, not in which model they call.
 */
@Configuration
public class AiConfig {

    // Read from application.properties, which in turn reads the
    // GEMINI_API_KEY environment variable. Never hardcode the key here.
    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.model.name:gemini-2.5-flash}")
    private String modelName;

    @Value("${gemini.temperature:0.4}")
    private Double temperature;

    @Bean
    public ChatModel chatModel() {
        return GoogleAiGeminiChatModel.builder()
                .apiKey(apiKey)
                .modelName(modelName)
                .temperature(temperature)
                .maxRetries(2)
                .logRequestsAndResponses(false)
                .build();
    }
}
