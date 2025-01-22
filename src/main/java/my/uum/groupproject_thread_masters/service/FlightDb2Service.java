package my.uum.groupproject_thread_masters.service;

import lombok.RequiredArgsConstructor;
import my.uum.groupproject_thread_masters.model.Flight;
import my.uum.groupproject_thread_masters.repository.FlightDb2Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(transactionManager = "db2TransactionManager", readOnly = true)
public class FlightDb2Service {

    private final FlightDb2Repository flightDb2Repository;

    public Page<Flight> getAllFlights(Pageable pageable) {
        return flightDb2Repository.findAll(pageable);
    }

    public Flight getFlightById(Long id) {
        return flightDb2Repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found with id: " + id));
    }

    public Page<Flight> getFlightsByCarrier(String carrier, Pageable pageable) {
        return flightDb2Repository.findByCarrier(carrier, pageable);
    }
}