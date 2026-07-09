package com.engineerx.engineerxai.controller;

import com.engineerx.engineerxai.agent.CodeReviewerAgent;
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
@RequestMapping("/api/agents/code-reviewer")
public class CodeReviewerController {

    private static final Logger log = LoggerFactory.getLogger(CodeReviewerController.class);

    private final CodeReviewerAgent codeReviewerAgent;

    public CodeReviewerController(CodeReviewerAgent codeReviewerAgent) {
        this.codeReviewerAgent = codeReviewerAgent;
    }

    @PostMapping("/chat")
    public ChatResponse chat(@Valid @RequestBody ChatRequest request) {
        log.info("CodeReviewerAgent received message for session [{}]", request.getSessionId());
        try {
            String reply = codeReviewerAgent.chat(request.getSessionId(), request.getMessage());
            return ChatResponse.of("code-reviewer", request.getSessionId(), reply);
        } catch (Exception ex) {
            throw new AiServiceException("Code Reviewer Agent failed to respond", ex);
        }
    }
}
