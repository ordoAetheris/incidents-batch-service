package com.incidents.batchservice.service;

import com.incidents.batchservice.repository.LogEntryRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
import java.util.stream.Collectors;

/**
 * BUG: findAll() loads ALL records into memory. With 1M rows → OOM.
 * Should use pagination or streaming.
 */
@Service @Primary
public class OomReportService extends BatchService {
    private final LogEntryRepository repository;
    public OomReportService(LogEntryRepository repository) { super(repository); this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public Map<String, Object> generateReport() {
        // BUG: loads ALL entries into List in memory
        var all = repository.findAll(); // 1M rows → OOM
        var bySource = all.stream().collect(Collectors.groupingBy(e -> e.getSource(), Collectors.counting()));
        return Map.of("totalEntries", all.size(), "bySource", bySource);
    }
}
