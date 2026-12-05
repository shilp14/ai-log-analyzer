package com.ai.log.analyzer.metrics;

import io.opentelemetry.api.OpenTelemetry;
import io.opentelemetry.api.trace.Tracer;
import org.springframework.stereotype.Component;

@Component
public class TracingService {
    private final Tracer tracer;

    public TracingService(OpenTelemetry openTelemetry) {
        this.tracer = openTelemetry.getTracer("ai-log-analyzer");
    }

    public Tracer getTracer() {
        return tracer;
    }
}
