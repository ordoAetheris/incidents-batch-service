package com.incidents.batchservice.controller;

import com.incidents.batchservice.service.BatchService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api")
public class BatchController {
    private final BatchService batchService;
    public BatchController(BatchService batchService) { this.batchService = batchService; }

    @PostMapping("/ingest")
    public Map<String, Object> ingest(@RequestParam(defaultValue = "100") int count,
                                       @RequestParam(defaultValue = "api") String source) {
        int ingested = batchService.ingestBatch(source, count);
        return Map.of("ingested", ingested, "total", batchService.count());
    }

    @GetMapping("/report")
    public Map<String, Object> report() { return batchService.generateReport(); }

    @GetMapping("/health")
    public Map<String, String> health() { return Map.of("status", "UP", "service", "batch-service"); }
}
