package com.incidents.batchservice.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * BUG: Scheduled task runs on Tomcat worker thread pool.
 * Report takes 30 seconds. During execution: one less worker thread available.
 * With Tomcat threads=10 and report every 30s: effectively 9 threads.
 * Multiple scheduled tasks = even fewer threads.
 */
@Component
public class ScheduledReport {
    private static final Logger log = LoggerFactory.getLogger(ScheduledReport.class);
    private final BatchService batchService;
    public ScheduledReport(BatchService batchService) { this.batchService = batchService; }

    @Scheduled(fixedRate = 30_000)
    public void generateReport() {
        log.info("Scheduled report starting on thread: {}", Thread.currentThread().getName());
        // BUG: heavy operation on shared thread pool
        try { Thread.sleep(15_000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        var report = batchService.generateReport();
        log.info("Report done: {}", report);
    }
}
