package com.incidents.batchservice.config;
import com.incidents.batchservice.service.BatchService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
@Component
public class DataSeeder implements ApplicationRunner {
    private final BatchService batchService;
    public DataSeeder(BatchService batchService) { this.batchService = batchService; }
    @Override
    public void run(ApplicationArguments args) {
        if (batchService.count() == 0) {
            batchService.ingestBatch("seed", 500);
        }
    }
}
