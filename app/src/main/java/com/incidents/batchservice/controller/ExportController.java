package com.incidents.batchservice.controller;

import com.incidents.batchservice.service.HumongousExporter;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api")
public class ExportController {
    private final HumongousExporter exporter;
    public ExportController(HumongousExporter exporter) { this.exporter = exporter; }
    @GetMapping("/export")
    public byte[] export(@RequestParam(defaultValue = "10000") int records) {
        return exporter.exportData(records);
    }
}
