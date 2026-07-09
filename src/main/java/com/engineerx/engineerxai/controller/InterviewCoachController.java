package com.engineerx.engineerxai.controller;

import com.engineerx.engineerxai.agent.InterviewCoachAgent;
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
@RequestMapping("/api/agents/interview-coach")
public class InterviewCoachController {

    private static final Logger log = LoggerFactory.getLogger(InterviewCoachController.class);

    private final InterviewCoachAgent interviewCoachAgent;

    public InterviewCoachController(InterviewCoachAgent interviewCoachAgent) {
        this.interviewCoachAgent = interviewCoachAgent;
    }

    @PostMapping("/chat")
    public ChatResponse chat(@Valid @RequestBody ChatRequest request) {
        log.info("InterviewCoachAgent received message for session [{}]", request.getSessionId());
        try {
            String reply = interviewCoachAgent.chat(request.getSessionId(), request.getMessage());
            return ChatResponse.of("interview-coach", request.getSessionId(), reply);
        } catch (Exception ex) {
            throw new AiServiceException("Interview Coach Agent failed to respond", ex);
        }
    }
}
