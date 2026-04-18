#!/bin/bash
BASE_URL=${1:-http://localhost:8080}
echo "Batch load: ingesting data + generating reports"
for i in $(seq 1 20); do
  curl -s -X POST "$BASE_URL/api/ingest?count=500&source=batch-$i" -o /dev/null
  REPORT=$(curl -s "$BASE_URL/api/report" 2>/dev/null)
  echo "[$(date +%H:%M:%S)] Batch $i done. $REPORT"
done
echo "Done"
