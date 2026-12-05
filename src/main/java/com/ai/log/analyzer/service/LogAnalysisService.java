package com.ai.log.analyzer.service;

import com.ai.log.analyzer.client.OllamaClient;
import com.ai.log.analyzer.metrics.LogAnalyserMetrics;
import com.ai.log.analyzer.metrics.TracingService;
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.StatusCode;
import io.opentelemetry.context.Scope;
import org.springframework.stereotype.Service;

@Service
public class LogAnalysisService {

     private final OllamaClient ollamaClient;
     private final LogAnalyserMetrics analyserMetrics;
     private final TracingService tracingService;

     public LogAnalysisService(OllamaClient ollamaClient, LogAnalyserMetrics logAnalyserMetrics, TracingService tracingService){
         this.ollamaClient = ollamaClient;
         this.analyserMetrics = logAnalyserMetrics;
         this.tracingService = tracingService;
     }

    public String analyze(String log) {

         analyserMetrics.incrementActiveRequests();

        String prompt = """
                You are a senior backend engineer analyzing
                application logs.

                Analyze the following log.

                Provide:
                1. Possible root cause
                2. Severity
                3. Potential impact
                4. Suggested investigation steps

                Do not claim certainty when the log does not
                contain enough information.

                Log:
                %s
                """.formatted(log);
         Span span = tracingService.getTracer().spanBuilder("log.analysis").startSpan();
        try (Scope scope = span.makeCurrent()){
            span.setAttribute("analysis.provider", "ollama");
            span.setAttribute("analysis.operation", "log-analysis");

            String response = ollamaClient.generate(prompt);
            analyserMetrics.recordSuccess();
            span.addEvent("log.analysis.completed");
            return response;
        }
        catch (RuntimeException runtimeException){
            span.recordException(runtimeException);
            span.setStatus(StatusCode.ERROR, "Log analysis failed");
             analyserMetrics.recordFailure();
             throw runtimeException;
        }
        finally {
           analyserMetrics.decrementActiveRequests();
           span.end();
        }

    }
}
