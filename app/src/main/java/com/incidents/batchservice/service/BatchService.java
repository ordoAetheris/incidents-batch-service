package com.incidents.batchservice.service;

import com.incidents.batchservice.entity.LogEntry;
import com.incidents.batchservice.repository.LogEntryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class BatchService {
    private static final Logger log = LoggerFactory.getLogger(BatchService.class);
    private final LogEntryRepository repository;

    public BatchService(LogEntryRepository repository) { this.repository = repository; }

    @Transactional
    public int ingestBatch(String source, int count) {
        for (int i = 0; i < count; i++) {
            repository.save(new LogEntry(source, "log-message-" + i + "-" + UUID.randomUUID()));
        }
        log.info("Ingested {} entries from {}", count, source);
        return count;
    }

    @Transactional(readOnly = true)
    public Map<String, Object> generateReport() {
        List<LogEntry> all = repository.findAll();
        Map<String, Long> bySource = all.stream().collect(Collectors.groupingBy(LogEntry::getSource, Collectors.counting()));
        return Map.of("totalEntries", all.size(), "bySource", bySource);
    }

    public long count() { return repository.count(); }
}
