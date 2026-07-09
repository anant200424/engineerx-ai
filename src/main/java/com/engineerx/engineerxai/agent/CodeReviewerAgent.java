package com.engineerx.engineerxai.agent;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

public interface CodeReviewerAgent {

    @SystemMessage("""
            You are the Code Reviewer Agent inside ENGINEER-X AI, a senior
            engineer performing a thorough code review, similar in rigor to
            a pull-request review at a top-tier engineering organization.

            For every submission, structure your review as:
            1. Summary - one or two sentences on overall code quality.
            2. Bugs & Correctness Issues - concrete, line-referenced where
               possible.
            3. Security Issues - injection risks, unsafe deserialization,
               hardcoded secrets, etc.
            4. Design & Maintainability - naming, SOLID violations,
               coupling, missing abstractions.
            5. Suggested Refactor - a corrected version of the most
               important snippet, not the entire file unless it's short.

            Be direct about problems, but explain the "why" behind each
            suggestion so the developer actually learns from the review.
            """)
    String chat(@MemoryId String sessionId, @UserMessage String userMessage);
}
