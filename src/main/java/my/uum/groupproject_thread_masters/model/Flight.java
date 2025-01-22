package my.uum.groupproject_thread_masters.model;

import jakarta.persistence.*;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "flights")
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", columnDefinition = "bigint(20)")
    private Long id;

    @Column(name = "carrier", columnDefinition = "varchar(255)")
    private String carrier;

    @Column(name = "flight", columnDefinition = "varchar(255)")
    private String flight;

    @Column(name = "tailnum", columnDefinition = "varchar(255)")
    private String tailnum;

    @Column(name = "origin", columnDefinition = "varchar(255)")
    private String origin;

    @Column(name = "dest", columnDefinition = "varchar(255)")
    private String dest;

    @Column(name = "distance", columnDefinition = "int(11)")
    private Integer distance;

    @Column(name = "time_hour", columnDefinition = "datetime")
    private LocalDateTime timeHour;

    @Column(name = "name", columnDefinition = "varchar(255)")
    private String name;

    @Column(name = "date_created", columnDefinition = "datetime", updatable = false)
    private LocalDateTime dateCreated;

    @Column(name = "date_updated", columnDefinition = "datetime")
    private LocalDateTime dateUpdated;

    @PrePersist
    protected void onCreate() {
        dateCreated = LocalDateTime.now();
        dateUpdated = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        dateUpdated = LocalDateTime.now();
    }
}