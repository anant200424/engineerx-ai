package com.engineerx.engineerxai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for ENGINEER-X AI.
 *
 * Running this class starts an embedded Tomcat server (default port 8080)
 * and boots up all Spring-managed beans: the Gemini chat model, the four
 * AI agents, their chat memory, and the REST controllers that expose them.
 *
 * In Eclipse: right-click this file -> Run As -> Java Application.
 */
@SpringBootApplication
public class EngineerXAiApplication {

    public static void main(String[] args) {
        SpringApplication.run(EngineerXAiApplication.class, args);
    }
}
