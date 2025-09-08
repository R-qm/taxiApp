package com.example.taxiApp.service;


import com.example.taxiApp.models.dto.request.PassengerOrderRequest;
import com.example.taxiApp.models.dto.response.OrderForDriverResponse;
import com.example.taxiApp.models.dto.response.OrderResponse;
import com.example.taxiApp.models.entity.Orders;
import jakarta.validation.constraints.NotNull;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface OrderService {

    OrderResponse createOrder(Authentication authentication, PassengerOrderRequest passengerOrderRequest);
    Orders getOrderById(Long id);
    List<OrderResponse> getAllPassengerOrders(Authentication authentication);
    List<OrderResponse> getAllPassengerOrdersSortedDate(Authentication authentication);
    void cancelOrder(Authentication authentication, Long orderId );
    double calculateDistance(@NotNull String start1, @NotNull String end1);
    boolean coordinateValidator(String coordinate);
    List<OrderForDriverResponse> getOrders(Authentication authentication);

//    Orders getOrdersByDriverId(Long driverId);
//    Orders updateOrder(Authentication authentication, PassengerOrderRequest passengerOrderRequest);
//    Orders deleteOrder(Authentication authentication, PassengerOrderRequest passengerOrderRequest);

}
