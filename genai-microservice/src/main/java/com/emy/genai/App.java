package com.emy.genai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import io.micrometer.core.instrument.MeterRegistry;

@SpringBootApplication
@RestController
public class App {

    private final MeterRegistry registry;

    public App(MeterRegistry registry) {
        this.registry = registry;
    }

    @PostMapping("/summarize")
    public String summarize(@RequestBody String text) {

        registry.counter("api_requests_total").increment();

        if (text.toLowerCase().contains("bad")) {
            registry.counter("api_blocked_content_total").increment();
            return "⚠️ Content blocked by moderation guardrail.";
        }

        return "Summary: " + text.substring(0, Math.min(40, text.length())) + "...";
    }

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }
}
