package com.ai.log.analyzer.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties(prefix = "ollama")
public record OllamaProperties(String model, String baseUrl, Duration connectTimeout, Duration readTimeout) {
}
