package my.uum.groupproject_thread_masters.repository;

import my.uum.groupproject_thread_masters.model.Flight;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Repository("flightDb3Repository")
@Transactional(transactionManager = "db3TransactionManager")
public interface FlightDb3Repository extends JpaRepository<Flight, Long> {
    Page<Flight> findByDateUpdatedGreaterThan(LocalDateTime dateTime, Pageable pageable);

    Page<Flight> findByCarrier(String carrier, Pageable pageable);

    Page<Flight> findByOriginAndDest(String origin, String dest, Pageable pageable);
}