package com.engineerx.engineerxai.exception;

/**
 * Thrown whenever a call to the underlying Gemini model fails - e.g. an
 * invalid/missing API key, a network timeout, or a rate limit. Controllers
 * catch the raw exception from LangChain4j and rethrow it as this type so
 * the global exception handler can return a clean, consistent error body
 * instead of leaking a raw stack trace to API callers.
 */
public class AiServiceException extends RuntimeException {

    public AiServiceException(String message) {
        super(message);
    }

    public AiServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
