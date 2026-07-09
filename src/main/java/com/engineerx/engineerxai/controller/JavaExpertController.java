package com.engineerx.engineerxai.controller;

import com.engineerx.engineerxai.agent.JavaExpertAgent;
import com.engineerx.engineerxai.dto.ChatRequest;
import com.engineerx.engineerxai.dto.ChatResponse;
import com.engineerx.engineerxai.exception.AiServiceException;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/agents/java-expert")
public class JavaExpertController {

    private static final Logger log = LoggerFactory.getLogger(JavaExpertController.class);

    private final JavaExpertAgent javaExpertAgent;

    public JavaExpertController(JavaExpertAgent javaExpertAgent) {
        this.javaExpertAgent = javaExpertAgent;
    }

    @PostMapping("/chat")
    public ChatResponse chat(@Valid @RequestBody ChatRequest request) {
        log.info("JavaExpertAgent received message for session [{}]", request.getSessionId());
        try {
            String reply = javaExpertAgent.chat(request.getSessionId(), request.getMessage());
            return ChatResponse.of("java-expert", request.getSessionId(), reply);
        } catch (Exception ex) {
            throw new AiServiceException("Java Expert Agent failed to respond", ex);
        }
    }
}
