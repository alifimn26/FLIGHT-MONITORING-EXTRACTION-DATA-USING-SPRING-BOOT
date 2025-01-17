package my.uum.groupproject_thread_masters.service;

import lombok.RequiredArgsConstructor;
import my.uum.groupproject_thread_masters.model.Flight;
import my.uum.groupproject_thread_masters.repository.FlightRepository;
import my.uum.groupproject_thread_masters.repository.FlightDb2Repository;
import my.uum.groupproject_thread_masters.repository.FlightDb3Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class FlightServiceImpl implements FlightService {

    private final FlightRepository flightRepository;
    private final FlightDb2Repository flightDb2Repository;
    private final FlightDb3Repository flightDb3Repository;

    // Database 1 operations
    @Override
    public Flight getFlightById(Long id) {
        return flightRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found with id: " + id));
    }

    @Override
    public Page<Flight> getFlightsByCarrier(String carrier, Pageable pageable) {
        return flightRepository.findByCarrier(carrier, pageable);
    }

    @Override
    public Page<Flight> getAllFlights(Pageable pageable) {
        return flightRepository.findAll(pageable);
    }

    @Override
    public Page<Flight> getUpdatedFlights(LocalDateTime since, Pageable pageable) {
        return flightRepository.findByDateUpdatedGreaterThan(since, pageable);
    }

    @Override
    @Transactional
    public Flight updateFlight(Flight flight) {
        return flightRepository.save(flight);
    }

    // Database 2 operations
    @Override
    public Flight getFlightByIdFromDb2(Long id) {
        return flightDb2Repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found with id: " + id + " in DB2"));
    }

    @Override
    public Page<Flight> getFlightsByCarrierFromDb2(String carrier, Pageable pageable) {
        return flightDb2Repository.findByCarrier(carrier, pageable);
    }

    @Override
    public Page<Flight> getAllFlightsFromDb2(Pageable pageable) {
        return flightDb2Repository.findAll(pageable);
    }

    @Override
    public Page<Flight> getUpdatedFlightsFromDb2(LocalDateTime since, Pageable pageable) {
        return flightDb2Repository.findByDateUpdatedGreaterThan(since, pageable);
    }

    @Override
    @Transactional
    public Flight updateFlightInDb2(Flight flight) {
        return flightDb2Repository.save(flight);
    }

    // Database 3 operations
    @Override
    public Flight getFlightByIdFromDb3(Long id) {
        return flightDb3Repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found with id: " + id + " in DB3"));
    }

    @Override
    public Page<Flight> getFlightsByCarrierFromDb3(String carrier, Pageable pageable) {
        return flightDb3Repository.findByCarrier(carrier, pageable);
    }

    @Override
    public Page<Flight> getAllFlightsFromDb3(Pageable pageable) {
        return flightDb3Repository.findAll(pageable);
    }

    @Override
    public Page<Flight> getUpdatedFlightsFromDb3(LocalDateTime since, Pageable pageable) {
        return flightDb3Repository.findByDateUpdatedGreaterThan(since, pageable);
    }

    @Override
    @Transactional
    public Flight updateFlightInDb3(Flight flight) {
        return flightDb3Repository.save(flight);
    }
}