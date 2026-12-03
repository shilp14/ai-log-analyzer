package com.ai.log.analyzer.controller;

import com.ai.log.analyzer.dto.LogAnalysisRequest;
import com.ai.log.analyzer.service.LogAnalysisService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("api/v1/logs")
public class LogAnalysisController {

    private final LogAnalysisService logAnalysisService;

     public LogAnalysisController(LogAnalysisService logAnalysisService){
         this.logAnalysisService = logAnalysisService;
     }

     @PostMapping("/analyze")
     public Map<String, Object> analyze(@Valid @RequestBody LogAnalysisRequest request){

         String analysis = logAnalysisService.analyze(request.log());

         return Map.of("analysis", analysis);
     }

}
