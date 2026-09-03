package com.devpulse.entity;

import com.devpulse.enums.ServiceStatus;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ServiceHealthTest {

    @Test
    void prePersistShouldSetLastCheckedWhenItIsNull() {
        ServiceHealth service = new ServiceHealth();
        service.name = "gateway";
        service.endpoint = "https://gateway.local/health";
        service.status = ServiceStatus.UP;

        service.prePersist();

        assertNotNull(service.lastChecked);
    }

    @Test
    void prePersistShouldKeepExistingLastCheckedWhenAlreadySet() {
        Instant fixedInstant = Instant.parse("2024-01-01T10:00:00Z");
        ServiceHealth service = new ServiceHealth();
        service.name = "gateway";
        service.endpoint = "https://gateway.local/health";
        service.status = ServiceStatus.DOWN;
        service.lastChecked = fixedInstant;

        service.prePersist();

        assertEquals(fixedInstant, service.lastChecked);
    }
}
