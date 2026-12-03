package com.ai.log.analyzer.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;

public record LogAnalysisRequest(@Valid @Size(max = 10000) String log) {
}
