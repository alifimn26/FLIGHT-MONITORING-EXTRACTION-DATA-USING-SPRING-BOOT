package my.uum.groupproject_thread_masters.service;

import my.uum.groupproject_thread_masters.model.Flight;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;

public interface FlightService {
    // Database 1 operations
    Flight getFlightById(Long id);

    Page<Flight> getFlightsByCarrier(String carrier, Pageable pageable);

    Page<Flight> getAllFlights(Pageable pageable);

    Page<Flight> getUpdatedFlights(LocalDateTime since, Pageable pageable);

    Flight updateFlight(Flight flight);

    void deleteFlight(Long id);

    // Database 2 operations
    Flight getFlightByIdFromDb2(Long id);

    Page<Flight> getFlightsByCarrierFromDb2(String carrier, Pageable pageable);

    Page<Flight> getAllFlightsFromDb2(Pageable pageable);

    Page<Flight> getUpdatedFlightsFromDb2(LocalDateTime since, Pageable pageable);

    Flight updateFlightInDb2(Flight flight);

    // Database 3 operations
    Flight getFlightByIdFromDb3(Long id);

    Page<Flight> getFlightsByCarrierFromDb3(String carrier, Pageable pageable);

    Page<Flight> getAllFlightsFromDb3(Pageable pageable);

    Page<Flight> getUpdatedFlightsFromDb3(LocalDateTime since, Pageable pageable);

    Flight updateFlightInDb3(Flight flight);

    // New CRUD operations
    Flight createFlight(Flight flight);

    // Recently updated flights
    Page<Flight> getRecentlyUpdatedFlights(Pageable pageable);
}