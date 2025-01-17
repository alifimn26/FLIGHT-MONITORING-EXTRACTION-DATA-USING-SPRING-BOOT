package my.uum.groupproject_thread_masters.controller;

import lombok.RequiredArgsConstructor;
import my.uum.groupproject_thread_masters.model.Flight;
import my.uum.groupproject_thread_masters.service.FlightService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/flights")
@RequiredArgsConstructor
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
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(flightService.getFlightsByCarrier(carrier, pageable));
    }

    // API 3: Get all flights (paginated)
    @GetMapping
    public ResponseEntity<Page<Flight>> getAllFlights(
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(flightService.getAllFlights(pageable));
    }
}