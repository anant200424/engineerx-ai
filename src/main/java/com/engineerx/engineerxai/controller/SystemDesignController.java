package com.engineerx.engineerxai.controller;

import com.engineerx.engineerxai.agent.SystemDesignAgent;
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
@RequestMapping("/api/agents/system-design")
public class SystemDesignController {

    private static final Logger log = LoggerFactory.getLogger(SystemDesignController.class);

    private final SystemDesignAgent systemDesignAgent;

    public SystemDesignController(SystemDesignAgent systemDesignAgent) {
        this.systemDesignAgent = systemDesignAgent;
    }

    @PostMapping("/chat")
    public ChatResponse chat(@Valid @RequestBody ChatRequest request) {
        log.info("SystemDesignAgent received message for session [{}]", request.getSessionId());
        try {
            String reply = systemDesignAgent.chat(request.getSessionId(), request.getMessage());
            return ChatResponse.of("system-design", request.getSessionId(), reply);
        } catch (Exception ex) {
            throw new AiServiceException("System Design Assistant failed to respond", ex);
        }
    }
}
