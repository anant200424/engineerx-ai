package com.engineerx.engineerxai;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Confirms the entire Spring context - config, all 4 agent beans, all
 * controllers - wires together correctly. This does NOT call the real
 * Gemini API, so it runs fully offline and won't fail due to network
 * access or a missing real API key.
 */
@SpringBootTest
class EngineerXAiApplicationTests {

    @Test
    void contextLoads() {
        // If the Spring context fails to start, this test fails.
        // Passing means every bean (agents, memory, controllers) wired up correctly.
    }
}
