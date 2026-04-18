package com.incidents.batchservice.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name = "log_entries")
public class LogEntry {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false) private String source;
    @Column(nullable = false) private String message;
    @Column(name = "created_at") private LocalDateTime createdAt = LocalDateTime.now();
    public LogEntry() {}
    public LogEntry(String source, String message) { this.source = source; this.message = message; }
    public Long getId() { return id; }
    public String getSource() { return source; }
    public String getMessage() { return message; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
