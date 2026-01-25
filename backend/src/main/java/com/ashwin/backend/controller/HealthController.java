package com.ashwin.backend.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/health")
@Tag(name = "Health", description = "Service health endpoints")
public class HealthController {

    @Operation(summary = "Health check")
    @GetMapping
    public Map<String, String> health() {
        return Map.of("status", "OK");
    }
}