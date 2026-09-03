package com.devpulse.resource;

import com.devpulse.entity.ServiceHealth;
import com.devpulse.enums.ServiceStatus;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.empty;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

@QuarkusTest
class ServiceHealthResourceIntegrationTest {

    @BeforeEach
    @Transactional
    void resetDatabase() {
        ServiceHealth.deleteAll();
    }

    @Test
    void shouldReturnEmptyListWhenThereAreNoServices() {
        given()
                .when()
                .get("/api/v1/services")
                .then()
                .statusCode(200)
                .body(".", empty());
    }

    @Test
    void shouldCreateNewServiceThroughHttpEndpoint() {
        ServiceHealth payload = new ServiceHealth();
        payload.name = "auth-service";
        payload.endpoint = "https://auth.local/health";
        payload.status = ServiceStatus.UP;
        payload.responseTimeMs = 150L;

        given()
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post("/api/v1/services")
                .then()
                .statusCode(201)
                .body("name", equalTo("auth-service"))
                .body("endpoint", equalTo("https://auth.local/health"))
                .body("status", equalTo("UP"))
                .body("lastChecked", notNullValue());
    }

    @Test
    void shouldDeleteExistingServiceThroughHttpEndpoint() {
        ServiceHealth payload = new ServiceHealth();
        payload.name = "billing-service";
        payload.endpoint = "https://billing.local/health";
        payload.status = ServiceStatus.DOWN;
        payload.responseTimeMs = 80L;

        String serviceId = given()
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post("/api/v1/services")
                .then()
                .statusCode(201)
                .extract()
                .path("id");

        given()
                .when()
                .delete("/api/v1/services/{id}", serviceId)
                .then()
                .statusCode(204);
    }

    @Test
    void shouldReturnNotFoundWhenDeletingUnknownService() {
        given()
                .when()
                .delete("/api/v1/services/{id}", UUID.randomUUID())
                .then()
                .statusCode(404);
    }
}
