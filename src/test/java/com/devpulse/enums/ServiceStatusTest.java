package com.devpulse.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ServiceStatusTest {

    @Test
    void shouldExposeAllSupportedStatuses() {
        assertArrayEquals(
                new ServiceStatus[] {ServiceStatus.UP, ServiceStatus.DEGRADED, ServiceStatus.DOWN},
                ServiceStatus.values()
        );
    }

    @Test
    void shouldResolveStatusByName() {
        assertEquals(ServiceStatus.DEGRADED, ServiceStatus.valueOf("DEGRADED"));
    }
}
