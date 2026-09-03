package com.devpulse.resource;

import com.devpulse.entity.ServiceHealth;
import com.devpulse.enums.ServiceStatus;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@QuarkusTest
class ServiceHealthResourceTest {

    private final ServiceHealthResource resource = new ServiceHealthResource();

    @BeforeEach
    @Transactional
    void resetDatabase() {
        ServiceHealth.deleteAll();
    }

    @Test
    @Transactional
    void shouldReturnAllExistingServices() {
        ServiceHealth service = new ServiceHealth();
        service.name = "auth-service";
        service.endpoint = "https://auth.local/health";
        service.status = ServiceStatus.UP;
        service.lastChecked = Instant.now();
        service.persist();

        List<ServiceHealth> services = resource.getAllServices();

        assertEquals(1, services.size());
        assertEquals("auth-service", services.get(0).name);
    }

    @Test
    @Transactional
    void shouldCreateNewService() {
        ServiceHealth payload = new ServiceHealth();
        payload.name = "billing-service";
        payload.endpoint = "https://billing.local/health";
        payload.status = ServiceStatus.DOWN;
        payload.responseTimeMs = 80L;

        Response response = resource.createService(payload);

        assertEquals(Response.Status.CREATED.getStatusCode(), response.getStatus());
        assertNotNull(payload.lastChecked);
        assertEquals(1L, ServiceHealth.count());
    }

    @Test
    @Transactional
    void shouldDeleteExistingService() {
        ServiceHealth service = new ServiceHealth();
        service.name = "gateway-service";
        service.endpoint = "https://gateway.local/health";
        service.status = ServiceStatus.DEGRADED;
        service.persist();

        Response response = resource.deleteService(service.id);

        assertEquals(Response.Status.NO_CONTENT.getStatusCode(), response.getStatus());
        assertEquals(0L, ServiceHealth.count());
    }

    @Test
    @Transactional
    void shouldReturnNotFoundWhenDeletingUnknownService() {
        Response response = resource.deleteService(UUID.randomUUID());

        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
    }
}
