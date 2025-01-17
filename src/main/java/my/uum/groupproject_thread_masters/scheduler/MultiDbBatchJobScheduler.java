package my.uum.groupproject_thread_masters.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import my.uum.groupproject_thread_masters.service.ExtractionMetricsService;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class MultiDbBatchJobScheduler {

    private final JobLauncher jobLauncher;
    private final Job multiDbExtractionJob;
    private final ExtractionMetricsService metricsService;

    @Scheduled(fixedRate = 60000) // Run every minute
    public void runBatchJobs() {
        LocalDateTime startTime = LocalDateTime.now();
        log.info("Starting multi-database extraction at: {}", startTime);

        try {
            // Start metrics tracking for each database
            metricsService.startExtraction("flight_db1");
            metricsService.startExtraction("flight_db2");
            metricsService.startExtraction("flight_db3");

            // Create job parameters with current timestamp
            JobParameters jobParameters = new JobParametersBuilder()
                    .addLong("time", System.currentTimeMillis())
                    .toJobParameters();

            // Run the job
            jobLauncher.run(multiDbExtractionJob, jobParameters);

            // Log completion
            LocalDateTime endTime = LocalDateTime.now();
            long totalDuration = java.time.Duration.between(startTime, endTime).toMillis();
            log.info("Multi-database extraction completed at: {}. Total duration: {} ms",
                    endTime, totalDuration);

        } catch (Exception e) {
            log.error("Error during multi-database extraction", e);
            metricsService.failExtraction("flight_db1", e.getMessage());
            metricsService.failExtraction("flight_db2", e.getMessage());
            metricsService.failExtraction("flight_db3", e.getMessage());
        }
    }
}