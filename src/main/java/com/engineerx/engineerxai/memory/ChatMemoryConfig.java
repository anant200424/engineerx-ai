package com.engineerx.engineerxai.memory;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Gives every conversation ("sessionId") its own sliding-window memory of
 * the last 20 messages, so each agent remembers what was said earlier in
 * the same session without mixing up different users' conversations.
 *
 * This is intentionally in-memory (a ConcurrentHashMap). If the app
 * restarts, conversation history is lost. Swapping this for a database-
 * backed ChatMemoryStore later is the natural next step toward
 * true "long-term memory" - noted here so it's an easy, well-understood
 * extension point rather than something you have to re-architect for.
 */
@Configuration
public class ChatMemoryConfig {

    @Bean
    public ChatMemoryProvider chatMemoryProvider() {
        Map<Object, ChatMemory> sessionMemories = new ConcurrentHashMap<>();

        return sessionId -> sessionMemories.computeIfAbsent(
                sessionId,
                id -> MessageWindowChatMemory.withMaxMessages(20)
        );
    }
}
