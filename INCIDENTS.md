# Batch Service — Production Incidents

| # | Ветка | Симптом | Сложность |
|---|-------|---------|-----------|
| 01 | `incident/01-batch-oom` | OOM при report на 1M records (findAll → List) | ★★☆ |
| 02 | `incident/02-scheduled-blocks-workers` | Scheduled report blocks Tomcat threads | ★★☆ |
| 03 | `incident/03-humongous-gc` | Large byte[] allocations → G1 humongous → Full GC | ★★★ |
| 04 | `incident/04-long-transaction` | 30-min batch holds DB connection → pool starvation | ★★★ |
