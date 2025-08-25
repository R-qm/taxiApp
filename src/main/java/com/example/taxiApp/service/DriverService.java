package com.example.taxiApp.service;

import com.example.taxiApp.models.dto.response.OrderForDriverResponse;
import com.example.taxiApp.models.entity.Orders;
import com.example.taxiApp.models.entity.Users;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface DriverService {
    String updateLocation (Authentication authentication, String location);
    List<OrderForDriverResponse> getOrders (Authentication authentication);
    String acceptOrder (Authentication authentication, Long orderId);
    String startOrder (Authentication authentication, Long orderId);
    String completeOrder (Authentication authentication, Long orderId);
}
