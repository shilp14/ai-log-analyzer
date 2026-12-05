package com.ai.log.analyzer.service;

import com.ai.log.analyzer.client.OllamaClient;
import com.ai.log.analyzer.metrics.LogAnalyserMetrics;
import org.springframework.stereotype.Service;

@Service
public class LogAnalysisService {

     private final OllamaClient ollamaClient;
     private final LogAnalyserMetrics analyserMetrics;

     public LogAnalysisService(OllamaClient ollamaClient, LogAnalyserMetrics logAnalyserMetrics){
         this.ollamaClient = ollamaClient;
         this.analyserMetrics = logAnalyserMetrics;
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

        try {

            String response = ollamaClient.generate(prompt);
            analyserMetrics.recordSuccess();
            return response;
        }
        catch (RuntimeException runtimeException){
             analyserMetrics.recordFailure();
             throw runtimeException;
        }
        finally {
           analyserMetrics.decrementActiveRequests();
        }

    }
}
