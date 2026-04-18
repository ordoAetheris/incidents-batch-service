package com.incidents.batchservice.service;

import com.incidents.batchservice.repository.LogEntryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * BUG: @Transactional on method that does 30s computation.
 * DB connection held for entire 30 seconds even though SQL takes 1ms.
 * HikariCP maxPoolSize=20 → 20 concurrent calls → pool exhausted.
 */
@Service
public class LongTransactionService {
    private static final Logger log = LoggerFactory.getLogger(LongTransactionService.class);
    private final LogEntryRepository repository;
    public LongTransactionService(LogEntryRepository repository) { this.repository = repository; }

    @Transactional // BUG: holds connection for entire method execution
    public String processAndReport(String source) {
        // 1ms: read data
        var entries = repository.findBySource(source);
        log.info("Found {} entries for source {}", entries.size(), source);

        // 30s: heavy computation (connection still held!)
        try { Thread.sleep(30_000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }

        // 1ms: write result
        return "Report for " + source + ": " + entries.size() + " entries";
    }
}
