package com.engineerx.engineerxai.config;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.request.ChatRequest;
import dev.langchain4j.model.chat.response.ChatResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class FallbackChatModel implements ChatModel {

    private static final Logger log = LoggerFactory.getLogger(FallbackChatModel.class);

    private final List<ChatModel> models;

    public FallbackChatModel(List<ChatModel> models) {
        if (models == null || models.isEmpty()) {
            throw new IllegalArgumentException("FallbackChatModel needs at least one underlying model");
        }
        this.models = models;
    }

    @Override
    public ChatResponse chat(ChatRequest chatRequest) {
        RuntimeException lastError = null;

        for (int i = 0; i < models.size(); i++) {
            try {
                ChatResponse response = models.get(i).chat(chatRequest);
                if (i > 0) {
                    log.info("Fallback model #{} answered successfully after earlier model(s) failed", i);
                }
                return response;
            } catch (RuntimeException ex) {
                lastError = ex;
                log.warn("Model #{} in fallback chain failed ({}), trying next model if available",
                        i, ex.getMessage());
            }
        }

        throw lastError;
    }
}