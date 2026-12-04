package com.ai.log.analyzer.exception;

public class OllamaTransientException extends  OllamaException{

    public OllamaTransientException(String message, Throwable cause) {
        super(message, cause);
    }
}
