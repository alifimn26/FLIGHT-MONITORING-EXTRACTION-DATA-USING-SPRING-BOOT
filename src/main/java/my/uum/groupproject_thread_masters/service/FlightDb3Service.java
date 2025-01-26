package my.uum.groupproject_thread_masters.service;

import lombok.RequiredArgsConstructor;
import my.uum.groupproject_thread_masters.model.Flight;
import my.uum.groupproject_thread_masters.repository.FlightDb3Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(transactionManager = "db3TransactionManager",readOnly = true)
public class FlightDb3Service {

    private final FlightDb3Repository flightDb3Repository;

    public Page<Flight> getAllFlights(Pageable pageable) {
        return flightDb3Repository.findAll(pageable);
    }

    public Flight getFlightById(Long id) {
        return flightDb3Repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found with id: " + id));
    }

    public Page<Flight> getFlightsByCarrier(String carrier, Pageable pageable) {
        return flightDb3Repository.findByCarrier(carrier, pageable);
    }
}