package my.uum.groupproject_thread_masters.repository;

import my.uum.groupproject_thread_masters.model.Flight;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDateTime;

@Repository("flightRepository")
@Transactional(transactionManager = "db1TransactionManager")
public interface FlightRepository extends JpaRepository<Flight, Long> {
    Page<Flight> findByDateUpdatedGreaterThan(LocalDateTime dateTime, Pageable pageable);

    // Find flights by carrier
    Page<Flight> findByCarrier(String carrier, Pageable pageable);

    // Find flights by origin and destination
    Page<Flight> findByOriginAndDest(String origin, String dest, Pageable pageable);
}