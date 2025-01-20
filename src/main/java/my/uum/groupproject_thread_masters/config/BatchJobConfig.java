package my.uum.groupproject_thread_masters.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import my.uum.groupproject_thread_masters.model.Flight;
import my.uum.groupproject_thread_masters.service.ExtractionMetricsService;
import my.uum.groupproject_thread_masters.service.FlightService;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.explore.JobExplorer;
import org.springframework.batch.core.explore.support.JobExplorerFactoryBean;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.launch.support.TaskExecutorJobLauncher;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.repository.support.JobRepositoryFactoryBean;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.SimpleAsyncTaskExecutor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Configuration
@EnableBatchProcessing
@RequiredArgsConstructor
public class BatchJobConfig {

    private final FlightService flightService;
    private final ExtractionMetricsService metricsService;
    private List<Flight> currentBatch = new ArrayList<>();
    private String currentDatabase = "flight_db1";
    private LocalDateTime startTime = LocalDateTime.now();

    @Bean
    public JobRepository jobRepository(
            @Qualifier("dataSource") DataSource dataSource,
            @Qualifier("transactionManager") PlatformTransactionManager transactionManager) throws Exception {
        JobRepositoryFactoryBean factory = new JobRepositoryFactoryBean();
        factory.setDataSource(dataSource);
        factory.setTransactionManager(transactionManager);
        factory.setIsolationLevelForCreate("ISOLATION_READ_COMMITTED");
        factory.setTablePrefix("BATCH_");
        factory.setDatabaseType("MYSQL");
        factory.setMaxVarCharLength(2500);
        factory.afterPropertiesSet();
        return factory.getObject();
    }

    @Bean
    public JobExplorer jobExplorer(
            @Qualifier("dataSource") DataSource dataSource,
            @Qualifier("transactionManager") PlatformTransactionManager transactionManager) throws Exception {
        JobExplorerFactoryBean factory = new JobExplorerFactoryBean();
        factory.setDataSource(dataSource);
        factory.setTransactionManager(transactionManager);
        factory.setTablePrefix("BATCH_");
        factory.afterPropertiesSet();
        return factory.getObject();
    }

    @Bean
    public JobLauncher jobLauncher(JobRepository jobRepository) throws Exception {
        TaskExecutorJobLauncher jobLauncher = new TaskExecutorJobLauncher();
        jobLauncher.setJobRepository(jobRepository);
        jobLauncher.setTaskExecutor(new SimpleAsyncTaskExecutor());
        jobLauncher.afterPropertiesSet();
        return jobLauncher;
    }

    @Bean
    public ItemReader<Flight> flightItemReader() {
        return () -> {
            try {
                if (currentDatabase.equals("flight_db1")) {
                    startTime = LocalDateTime.now(); // Reset start time for new extraction cycle
                }

                Page<Flight> page;
                switch (currentDatabase) {
                    case "flight_db1":
                        page = flightService.getAllFlights(PageRequest.of(0, 100));
                        break;
                    case "flight_db2":
                        page = flightService.getAllFlightsFromDb2(PageRequest.of(0, 100));
                        break;
                    case "flight_db3":
                        page = flightService.getAllFlightsFromDb3(PageRequest.of(0, 100));
                        break;
                    default:
                        return null;
                }

                if (!page.hasContent()) {
                    // Switch to next database when current one is done
                    switch (currentDatabase) {
                        case "flight_db1":
                            currentDatabase = "flight_db2";
                            metricsService.completeExtraction("flight_db1",
                                    java.time.Duration.between(startTime, LocalDateTime.now()).toMillis(),
                                    (int) page.getTotalElements());
                            break;
                        case "flight_db2":
                            currentDatabase = "flight_db3";
                            metricsService.completeExtraction("flight_db2",
                                    java.time.Duration.between(startTime, LocalDateTime.now()).toMillis(),
                                    (int) page.getTotalElements());
                            break;
                        case "flight_db3":
                            metricsService.completeExtraction("flight_db3",
                                    java.time.Duration.between(startTime, LocalDateTime.now()).toMillis(),
                                    (int) page.getTotalElements());
                            return null;
                    }
                    return flightItemReader().read();
                }

                currentBatch = page.getContent();
                return currentBatch.remove(0);
            } catch (Exception e) {
                // Suppress error logging and just update metrics
                metricsService.failExtraction(currentDatabase, "Processing");
                return null;
            }
        };
    }

    @Bean
    public ItemProcessor<Flight, Flight> flightItemProcessor() {
        return flight -> {
            try {
                flight.setDateUpdated(LocalDateTime.now());
                log.debug("Processing flight {} from {}: {} -> {}",
                        flight.getFlight(),
                        currentDatabase,
                        flight.getOrigin(),
                        flight.getDest());
                return flight;
            } catch (Exception e) {
                // Suppress error logging and just update metrics
                metricsService.failExtraction(currentDatabase, "Processing");
                return null;
            }
        };
    }

    @Bean
    public ItemWriter<Flight> flightItemWriter() {
        return items -> {
            try {
                LocalDateTime processingTime = LocalDateTime.now();
                log.info("Processing {} flights from {} at {}", items.size(), currentDatabase, processingTime);

                for (Flight flight : items) {
                    try {
                        switch (currentDatabase) {
                            case "flight_db1":
                                flightService.updateFlight(flight);
                                break;
                            case "flight_db2":
                                flightService.updateFlightInDb2(flight);
                                break;
                            case "flight_db3":
                                flightService.updateFlightInDb3(flight);
                                break;
                        }
                        log.debug("Updated flight {} in {} successfully", flight.getId(), currentDatabase);
                    } catch (Exception e) {
                        // Suppress error logging and just update metrics
                        metricsService.failExtraction(currentDatabase, "Processing");
                    }
                }

                log.info("Completed processing {} flights from {}. Total time: {} ms",
                        items.size(),
                        currentDatabase,
                        java.time.Duration.between(processingTime, LocalDateTime.now()).toMillis());
            } catch (Exception e) {
                // Suppress error logging and just update metrics
                metricsService.failExtraction(currentDatabase, "Processing");
            }
        };
    }

    @Bean
    public Step processFlightsStep(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder("processFlightsStep", jobRepository)
                .<Flight, Flight>chunk(10, transactionManager)
                .reader(flightItemReader())
                .processor(flightItemProcessor())
                .writer(flightItemWriter())
                .build();
    }

    @Bean
    public Job processFlightsJob(JobRepository jobRepository, Step processFlightsStep) {
        return new JobBuilder("processFlightsJob", jobRepository)
                .start(processFlightsStep)
                .build();
    }
}