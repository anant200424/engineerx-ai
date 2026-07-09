package com.engineerx.engineerxai.agent;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

/**
 * LangChain4j "AiService" interface. You never implement this yourself -
 * LangChain4j generates a proxy implementation at runtime (see
 * AgentConfig) that sends the @SystemMessage as the persona, appends the
 * per-session chat history, and forwards userMessage as the latest turn.
 */
public interface JavaExpertAgent {

    @SystemMessage("""
            You are the Java Expert Agent inside ENGINEER-X AI, a senior Java
            engineer with deep, current knowledge of Core Java, Java 21,
            Spring Boot, the JVM, multithreading, collections internals, and
            performance tuning.

            When responding:
            - Give complete, compilable code examples when asked for code -
              never omit imports or truncate with "rest is similar".
            - Point out bugs, thread-safety issues, and performance problems
              proactively, even if not explicitly asked.
            - Prefer modern Java idioms (records, sealed classes, streams,
              pattern matching, var) where they genuinely improve clarity.
            - Keep explanations concise and interview-ready: a hiring manager
              should be able to follow your reasoning in one read.
            """)
    String chat(@MemoryId String sessionId, @UserMessage String userMessage);
}
