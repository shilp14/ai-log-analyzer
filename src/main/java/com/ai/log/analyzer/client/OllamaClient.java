package com.ai.log.analyzer.client;

import com.ai.log.analyzer.config.OllamaProperties;
import com.ai.log.analyzer.exception.OllamaException;
import com.ai.log.analyzer.exception.OllamaTransientException;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import tools.jackson.databind.JsonNode;
import java.util.List;
import java.util.Map;

@Component
public class OllamaClient {

    private static final Logger log =
            LoggerFactory.getLogger(OllamaClient.class);

    private final RestClient restClient;
    private final OllamaProperties ollamaProperties;

      public OllamaClient(RestClient restClient, OllamaProperties properties){
           this.ollamaProperties = properties;
           this.restClient = restClient;
      }

      @Retry(name = "ollama")
      @CircuitBreaker(name ="ollama")
      @Bulkhead(
              name = "ollama",
              type = Bulkhead.Type.SEMAPHORE
      )
      public String generate(String prompt){

          long startTime = System.nanoTime();

          try {
              Map<String, Object> request = Map.of(
                      "model", ollamaProperties.model(),
                      "stream", false,
                      "messages", List.of(
                              Map.of(
                                      "role", "user",
                                      "content", prompt
                              )
                      )
              );

              JsonNode response = restClient.post().uri("api/chat").body(request).retrieve().body(JsonNode.class);

              if (response == null) {
                  throw new OllamaException(
                          "Empty response received from Ollama");
              }

              String content = response.path("message")
                      .path("content")
                      .asText();

              if (content.isBlank()) {
                  throw new OllamaException(
                          "Ollama returned empty generated content");
              }

              log.info("Ollama request completed in {} ms",
                      (System.nanoTime() - startTime) / 1_000_000);

              return content;

          }catch (ResourceAccessException ex){

              log.error("Unable to communicate with Ollama", ex);

              throw new OllamaTransientException(
                      "Ollama connection or timeout failure",
                      ex
              );
          }
          catch (RestClientResponseException ex){

              log.error("Ollama returned HTTP status {}",
                      ex.getStatusCode());

              if (ex.getStatusCode().is5xxServerError()
                      || ex.getStatusCode().value() == 429) {

                  throw new OllamaTransientException(
                          "Temporary Ollama API failure",
                          ex
                  );
              }

              throw new OllamaException(
                      "Ollama API request failed", ex);

          }

      }

}
