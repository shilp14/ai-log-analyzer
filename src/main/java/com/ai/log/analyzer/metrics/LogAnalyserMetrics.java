package com.ai.log.analyzer.metrics;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicInteger;

@Component
public class LogAnalyserMetrics {

    private final Counter successCounter;
    private final Counter failureCounter;
    private final AtomicInteger activeRequests;
    private final Timer ollamaTimer;
    private final MeterRegistry meterRegistry;

       public LogAnalyserMetrics(MeterRegistry meterRegistry){
           this.meterRegistry = meterRegistry;
           this.successCounter = Counter.builder("log.analysis.requests").tag("outcome", "success").description("Total successful log analysis requests").register(meterRegistry);
           this.failureCounter = Counter.builder("log.analysis.requests").tag("outcome", "failure").description("Total failure log analysis requests").register(meterRegistry);
           this.activeRequests = new AtomicInteger(0);
           Gauge.builder("log.analysis.active", activeRequests,
                           AtomicInteger::get)
                   .description("Currently active log analysis requests")
                   .register(meterRegistry);
           this.ollamaTimer = Timer.builder("ollama.request.duration")
                   .description("Time taken by Ollama requests")
                   .publishPercentileHistogram()
                   .register(meterRegistry);
       }
    public void recordSuccess() {
        successCounter.increment();
    }

    public void recordFailure() {
        failureCounter.increment();
    }

    public void incrementActiveRequests() {
        activeRequests.incrementAndGet();
    }

    public void decrementActiveRequests() {
        activeRequests.decrementAndGet();
    }

    public Timer.Sample startOllamaTimer() {
        return Timer.start(meterRegistry);
    }

    public void stopOllamaTimer(Timer.Sample sample) {
        sample.stop(ollamaTimer);
    }


}
