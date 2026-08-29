package com.devpulse.repository;

import com.devpulse.entity.ServiceHealth;
import java.util.List;

public interface ServiceHealthRepository {
    List<ServiceHealth> findAll();
    ServiceHealth findByName(String name);
    void save(ServiceHealth serviceHealth);
}
