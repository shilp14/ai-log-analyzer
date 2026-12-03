package com.ai.log.analyzer.service;

import com.ai.log.analyzer.client.OllamaClient;
import org.springframework.stereotype.Service;

@Service
public class LogAnalysisService {

     private final OllamaClient ollamaClient;

     public LogAnalysisService(OllamaClient ollamaClient){
         this.ollamaClient = ollamaClient;
     }

    public String analyze(String log) {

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

        return ollamaClient.generate(prompt);
    }
}
