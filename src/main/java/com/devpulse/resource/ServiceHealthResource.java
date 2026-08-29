package com.devpulse.resource;

import com.devpulse.entity.ServiceHealth;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.osgi.annotation.versioning.ConsumerType;

import java.awt.*;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Path("api/v1/services")
@Produces(MediaType.APPLICATION_JSON)
@ConsumerType()
public class ServiceHealthResource {
    @GET
    public List<ServiceHealth> getAllServices() {

        return ServiceHealth.listAll();

    }
    @POST
    @Transactional
    public Response createService(ServiceHealth serviceHealth) {
        serviceHealth.lastChecked = Instant.now();
        serviceHealth.persist();
        return Response.status(Response.Status.CREATED).entity(serviceHealth).build();
    }
    @DELETE
    @Path("{id}")
    @Transactional
    public Response deleteService(@PathParam("id") UUID id) {
        return ServiceHealth.<ServiceHealth>findByIdOptional(id)
                .map(entity -> {
                    entity.delete();
                    return Response.noContent().build();
                })
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }
}
