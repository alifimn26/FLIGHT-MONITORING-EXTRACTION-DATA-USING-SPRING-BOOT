package my.uum.groupproject_thread_masters.controller;

import lombok.RequiredArgsConstructor;
import my.uum.groupproject_thread_masters.model.Flight;
import my.uum.groupproject_thread_masters.model.ApiStatus;
import my.uum.groupproject_thread_masters.service.FlightDb3Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/db3/flights")
@RequiredArgsConstructor
@CrossOrigin(origins = { "http://localhost:8080", "http://localhost:8081",
        "http://localhost:8082" }, allowedHeaders = "*")
public class FlightDb3Controller {

    private final FlightDb3Service flightDb3Service;

    @GetMapping("/health")
    public ResponseEntity<ApiStatus> healthCheck() {
        long startTime = System.currentTimeMillis();
        try {
            // Test database connection by fetching first page
            flightDb3Service.getAllFlights(PageRequest.of(0, 1));

            long responseTime = System.currentTimeMillis() - startTime;

            ApiStatus status = ApiStatus.builder()
                    .apiName("Flight DB3 API")
                    .status("UP")
                    .lastChecked(LocalDateTime.now())
                    .message("API is functioning normally")
                    .responseTime(responseTime)
                    .databaseStatus(ApiStatus.DatabaseStatus.builder()
                            .name("flight_db3")
                            .isConnected(true)
                            .message("Database connection successful")
                            .lastSuccessfulQuery(System.currentTimeMillis())
                            .build())
                    .build();

            return ResponseEntity.ok(status);
        } catch (Exception e) {
            long responseTime = System.currentTimeMillis() - startTime;

            ApiStatus status = ApiStatus.builder()
                    .apiName("Flight DB3 API")
                    .status("DOWN")
                    .lastChecked(LocalDateTime.now())
                    .message("API encountered an error: " + e.getMessage())
                    .responseTime(responseTime)
                    .databaseStatus(ApiStatus.DatabaseStatus.builder()
                            .name("flight_db3")
                            .isConnected(false)
                            .message("Database connection failed: " + e.getMessage())
                            .lastSuccessfulQuery(null)
                            .build())
                    .build();

            return ResponseEntity.status(503).body(status);
        }
    }

    @GetMapping
    public ResponseEntity<Page<Flight>> getAllFlights(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        Sort.Direction sortDirection = Sort.Direction.fromString(direction.toUpperCase());
        return ResponseEntity.ok(flightDb3Service.getAllFlights(
                PageRequest.of(page, size, Sort.by(sortDirection, sortBy))));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Flight> getFlightById(@PathVariable Long id) {
        return ResponseEntity.ok(flightDb3Service.getFlightById(id));
    }

    @GetMapping("/carrier/{carrier}")
    public ResponseEntity<Page<Flight>> getFlightsByCarrier(
            @PathVariable String carrier,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(flightDb3Service.getFlightsByCarrier(carrier, PageRequest.of(page, size)));
    }
}