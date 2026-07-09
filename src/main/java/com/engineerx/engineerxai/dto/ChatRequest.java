package com.engineerx.engineerxai.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Incoming request body for every agent's /chat endpoint.
 *
 * sessionId lets the same person have multiple independent conversations
 * (e.g. one tab per agent) without their message histories bleeding into
 * each other. If you don't care about that yet, just send any fixed
 * string like "default".
 */
public class ChatRequest {

    @NotBlank(message = "sessionId must not be blank")
    private String sessionId;

    @NotBlank(message = "message must not be blank")
    private String message;

    public ChatRequest() {
    }

    public ChatRequest(String sessionId, String message) {
        this.sessionId = sessionId;
        this.message = message;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
