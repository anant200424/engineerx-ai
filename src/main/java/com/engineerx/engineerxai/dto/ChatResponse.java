package com.engineerx.engineerxai.dto;

import java.time.Instant;

/**
 * Outgoing response body returned by every agent endpoint.
 */
public class ChatResponse {

    private String agent;
    private String sessionId;
    private String reply;
    private Instant timestamp;

    public ChatResponse() {
    }

    public ChatResponse(String agent, String sessionId, String reply, Instant timestamp) {
        this.agent = agent;
        this.sessionId = sessionId;
        this.reply = reply;
        this.timestamp = timestamp;
    }

    public static ChatResponse of(String agent, String sessionId, String reply) {
        return new ChatResponse(agent, sessionId, reply, Instant.now());
    }

    public String getAgent() {
        return agent;
    }

    public void setAgent(String agent) {
        this.agent = agent;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getReply() {
        return reply;
    }

    public void setReply(String reply) {
        this.reply = reply;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }
}
