package my.uum.groupproject_thread_masters.controller;

import lombok.RequiredArgsConstructor;
import my.uum.groupproject_thread_masters.model.Flight;
import my.uum.groupproject_thread_masters.service.FlightService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/flights")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FlightController {

    private final FlightService flightService;

    // API 1: Get flight details by ID
    @GetMapping("/{id}")
    public ResponseEntity<Flight> getFlightById(@PathVariable Long id) {
        return ResponseEntity.ok(flightService.getFlightById(id));
    }

    // API 2: Get flights by carrier (paginated)
    @GetMapping("/carrier/{carrier}")
    public ResponseEntity<Page<Flight>> getFlightsByCarrier(
            @PathVariable String carrier,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(flightService.getFlightsByCarrier(carrier, PageRequest.of(page, size)));
    }

    // API 3: Get all flights (paginated)
    @GetMapping
    public ResponseEntity<Page<Flight>> getAllFlights(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        Sort.Direction sortDirection = Sort.Direction.fromString(direction.toUpperCase());
        return ResponseEntity.ok(flightService.getAllFlights(
                PageRequest.of(page, size, Sort.by(sortDirection, sortBy))));
    }

    @PostMapping
    public ResponseEntity<Flight> createFlight(@RequestBody Flight flight) {
        flight.setDateCreated(LocalDateTime.now());
        flight.setDateUpdated(LocalDateTime.now());
        return ResponseEntity.ok(flightService.createFlight(flight));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Flight> updateFlight(
            @PathVariable Long id,
            @RequestBody Flight flight) {
        flight.setId(id);
        flight.setDateUpdated(LocalDateTime.now());
        return ResponseEntity.ok(flightService.updateFlight(flight));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFlight(@PathVariable Long id) {
        flightService.deleteFlight(id);
        return ResponseEntity.ok().build();
    }

    // New endpoint for recently updated flights
    @GetMapping("/updated")
    public ResponseEntity<Page<Flight>> getRecentlyUpdatedFlights(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        LocalDateTime since = LocalDateTime.now().minusHours(24); // Last 24 hours
        return ResponseEntity.ok(flightService.getUpdatedFlights(since, PageRequest.of(page, size)));
    }
}