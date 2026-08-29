package com.devpulse.entity;

import com.devpulse.enums.ServiceStatus;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "services_health")
public class ServiceHealth extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    @Column(nullable = false)
    public String name;

    @Column(nullable = false)
    public String endpoint;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    public ServiceStatus status;

    @Column(name = "response_time_ms")
    public Long responseTimeMs;

    @Column(name = "last_checked")
    public Instant lastChecked;

    @PrePersist
    public void prePersist() {
        if (this.lastChecked == null) {
            this.lastChecked = Instant.now();
        }
    }
}