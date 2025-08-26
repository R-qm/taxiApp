package com.example.taxiApp.dao;

import com.example.taxiApp.models.dto.response.PassengerOrderResponse;
import com.example.taxiApp.models.entity.Orders;
import com.example.taxiApp.models.entity.Users;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Orders, Long> {
    Orders getOrdersByDriver(Users driver);

    Orders getOrdersByPassenger(@NotNull Users passenger);

    List<Orders> getAllByPassenger(@NotNull Users passenger);

}