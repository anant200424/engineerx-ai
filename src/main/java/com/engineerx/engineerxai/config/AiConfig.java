package com.engineerx.engineerxai.config;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class AiConfig {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.model.names:gemini-2.5-flash,gemini-2.0-flash,gemini-2.0-flash-lite}")
    private String modelNamesCsv;

    @Value("${gemini.temperature:0.4}")
    private Double temperature;

    @Bean
    public ChatModel chatModel() {
        List<ChatModel> chain = new ArrayList<>();
        for (String name : modelNamesCsv.split(",")) {
            String trimmed = name.trim();
            if (trimmed.isEmpty()) continue;
            chain.add(GoogleAiGeminiChatModel.builder()
                    .apiKey(apiKey)
                    .modelName(trimmed)
                    .temperature(temperature)
                    .maxRetries(1)
                    .logRequestsAndResponses(false)
                    .build());
        }
        return new FallbackChatModel(chain);
    }
}