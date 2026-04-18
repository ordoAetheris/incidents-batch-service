package com.incidents.batchservice.controller;

import com.incidents.batchservice.service.LongTransactionService;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api")
public class LongReportController {
    private final LongTransactionService service;
    public LongReportController(LongTransactionService service) { this.service = service; }
    @GetMapping("/long-report")
    public Map<String, String> longReport(@RequestParam(defaultValue = "seed") String source) {
        return Map.of("result", service.processAndReport(source));
    }
}
