package com.example.taxiApp.repository;

import com.example.taxiApp.models.entity.Tariff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TariffRepository extends JpaRepository<Tariff, Long> {
    Tariff findByName(String name);
}