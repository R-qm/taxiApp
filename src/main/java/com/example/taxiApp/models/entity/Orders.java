package com.example.taxiApp.models.entity;

import com.example.taxiApp.models.enums.OrderStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity

public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id", nullable = false)
    private Long id;

    @NotNull
    @Column(name = "\"startLocation\"", nullable = false)
    private String startLocation;

    @NotNull
    @Column(name = "\"endLocation\"", nullable = false)
    private String endLocation;

    @Column(name = "\"distanceKm\"", nullable = false)
    private Double distanceKm;

    @NotNull
    @ManyToOne
    @JoinColumn(nullable = false)
    private Tariff tariff;

    @NotNull
    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @NotNull
    @Column(name = "status", nullable = false)
    private OrderStatus status;

    @NotNull
    @Column(name = "\"createdAt\"", nullable = false)
    private Instant createdAt;

    @Column(name = "\"updatedAt\"", nullable = false)
    private Instant updatedAt;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "\"passengerId\"", nullable = false)
    private Users passenger;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"driverId\"")
    private Users driver;

}