package my.uum.groupproject_thread_masters.service;

import lombok.Data;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ExtractionMetricsService {

    private final ConcurrentHashMap<String, ExtractionMetric> metrics = new ConcurrentHashMap<>();

    @Data
    public static class ExtractionMetric {
        private LocalDateTime lastExtractionTime;
        private long extractionDurationMs;
        private int recordsExtracted;
        private String status;
    }

    public void startExtraction(String databaseName) {
        ExtractionMetric metric = new ExtractionMetric();
        metric.setLastExtractionTime(LocalDateTime.now());
        metric.setStatus("IN_PROGRESS");
        metrics.put(databaseName, metric);
    }

    public void completeExtraction(String databaseName, long durationMs, int recordsExtracted) {
        ExtractionMetric metric = metrics.get(databaseName);
        if (metric != null) {
            metric.setExtractionDurationMs(durationMs);
            metric.setRecordsExtracted(recordsExtracted);
            metric.setStatus("COMPLETED");
        }
    }

    public void failExtraction(String databaseName, String error) {
        ExtractionMetric metric = metrics.get(databaseName);
        if (metric != null) {
            metric.setStatus("FAILED: " + error);
        }
    }

    public ExtractionMetric getMetrics(String databaseName) {
        return metrics.get(databaseName);
    }

    public ConcurrentHashMap<String, ExtractionMetric> getAllMetrics() {
        return metrics;
    }

    public long getTotalExtractionTime() {
        return metrics.values().stream()
                .mapToLong(ExtractionMetric::getExtractionDurationMs)
                .sum();
    }
}