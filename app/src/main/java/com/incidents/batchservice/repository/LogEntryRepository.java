package com.incidents.batchservice.repository;
import com.incidents.batchservice.entity.LogEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface LogEntryRepository extends JpaRepository<LogEntry, Long> {
    List<LogEntry> findBySource(String source);
}
