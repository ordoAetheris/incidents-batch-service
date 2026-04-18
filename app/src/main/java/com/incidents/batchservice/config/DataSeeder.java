package com.incidents.batchservice.config;
import com.incidents.batchservice.service.BatchService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
@Component
public class DataSeeder implements ApplicationRunner {
    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);
    private final BatchService batchService;
    public DataSeeder(BatchService batchService) { this.batchService = batchService; }
    @Override
    public void run(ApplicationArguments args) {
        if (batchService.count() == 0) {
            log.info("Seeding 50K entries for OOM incident...");
            for (int i = 0; i < 50; i++) {
                batchService.ingestBatch("source-" + (i % 10), 1000);
            }
            log.info("Seeded 50K entries");
        }
    }
}
