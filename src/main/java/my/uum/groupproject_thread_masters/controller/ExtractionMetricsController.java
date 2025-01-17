package my.uum.groupproject_thread_masters.controller;

import lombok.RequiredArgsConstructor;
import my.uum.groupproject_thread_masters.service.ExtractionMetricsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/metrics")
@RequiredArgsConstructor
public class ExtractionMetricsController {

    private final ExtractionMetricsService metricsService;

    @GetMapping
    public ResponseEntity<Map<String, ExtractionMetricsService.ExtractionMetric>> getAllMetrics() {
        return ResponseEntity.ok(metricsService.getAllMetrics());
    }

    @GetMapping("/{databaseName}")
    public ResponseEntity<ExtractionMetricsService.ExtractionMetric> getMetricsForDatabase(
            @PathVariable String databaseName) {
        ExtractionMetricsService.ExtractionMetric metric = metricsService.getMetrics(databaseName);
        if (metric != null) {
            return ResponseEntity.ok(metric);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/total-time")
    public ResponseEntity<Long> getTotalExtractionTime() {
        return ResponseEntity.ok(metricsService.getTotalExtractionTime());
    }
}