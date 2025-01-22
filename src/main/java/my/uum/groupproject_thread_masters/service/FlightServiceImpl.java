package my.uum.groupproject_thread_masters.service;

import lombok.RequiredArgsConstructor;
import my.uum.groupproject_thread_masters.model.Flight;
import my.uum.groupproject_thread_masters.repository.FlightRepository;
import my.uum.groupproject_thread_masters.repository.FlightDb2Repository;
import my.uum.groupproject_thread_masters.repository.FlightDb3Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
@Transactional(transactionManager = "db1TransactionManager", readOnly = true)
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
    @Transactional(transactionManager = "db1TransactionManager")
    public Flight updateFlight(Flight flight) {
        flight.setDateUpdated(LocalDateTime.now());
        return flightRepository.save(flight);
    }

    @Override
    @Transactional(transactionManager = "db1TransactionManager")
    public void deleteFlight(Long id) {
        flightRepository.deleteById(id);
    }

    // Database 2 operations
    @Override
    @Transactional(transactionManager = "db2TransactionManager", readOnly = true)
    public Flight getFlightByIdFromDb2(Long id) {
        return flightDb2Repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found with id: " + id + " in DB2"));
    }

    @Override
    @Transactional(transactionManager = "db2TransactionManager", readOnly = true)
    public Page<Flight> getFlightsByCarrierFromDb2(String carrier, Pageable pageable) {
        return flightDb2Repository.findByCarrier(carrier, pageable);
    }

    @Override
    @Transactional(transactionManager = "db2TransactionManager", readOnly = true)
    public Page<Flight> getAllFlightsFromDb2(Pageable pageable) {
        return flightDb2Repository.findAll(pageable);
    }

    @Override
    @Transactional(transactionManager = "db2TransactionManager", readOnly = true)
    public Page<Flight> getUpdatedFlightsFromDb2(LocalDateTime since, Pageable pageable) {
        return flightDb2Repository.findByDateUpdatedGreaterThan(since, pageable);
    }

    @Override
    @Transactional(transactionManager = "db2TransactionManager")
    public Flight updateFlightInDb2(Flight flight) {
        flight.setDateUpdated(LocalDateTime.now());
        return flightDb2Repository.save(flight);
    }

    // Database 3 operations
    @Override
    @Transactional(transactionManager = "db3TransactionManager", readOnly = true)
    public Flight getFlightByIdFromDb3(Long id) {
        return flightDb3Repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found with id: " + id + " in DB3"));
    }

    @Override
    @Transactional(transactionManager = "db3TransactionManager", readOnly = true)
    public Page<Flight> getFlightsByCarrierFromDb3(String carrier, Pageable pageable) {
        return flightDb3Repository.findByCarrier(carrier, pageable);
    }

    @Override
    @Transactional(transactionManager = "db3TransactionManager", readOnly = true)
    public Page<Flight> getAllFlightsFromDb3(Pageable pageable) {
        return flightDb3Repository.findAll(pageable);
    }

    @Override
    @Transactional(transactionManager = "db3TransactionManager", readOnly = true)
    public Page<Flight> getUpdatedFlightsFromDb3(LocalDateTime since, Pageable pageable) {
        return flightDb3Repository.findByDateUpdatedGreaterThan(since, pageable);
    }

    @Override
    @Transactional(transactionManager = "db3TransactionManager")
    public Flight updateFlightInDb3(Flight flight) {
        flight.setDateUpdated(LocalDateTime.now());
        return flightDb3Repository.save(flight);
    }

    // New CRUD operations
    @Override
    @Transactional(transactionManager = "db1TransactionManager")
    public Flight createFlight(Flight flight) {
        flight.setDateCreated(LocalDateTime.now());
        flight.setDateUpdated(LocalDateTime.now());
        return flightRepository.save(flight);
    }

    // Recently updated flights
    @Override
    @Transactional(transactionManager = "db1TransactionManager", readOnly = true)
    public Page<Flight> getRecentlyUpdatedFlights(Pageable pageable) {
        // Get flights updated in the last 24 hours
        LocalDateTime oneDayAgo = LocalDateTime.now().minus(24, ChronoUnit.HOURS);
        return flightRepository.findByDateUpdatedGreaterThan(oneDayAgo, pageable);
    }
}