package com.example.taxiApp.service;


import com.example.taxiApp.models.dto.request.OrderRequest;
import com.example.taxiApp.models.entity.Orders;
import org.springframework.security.core.Authentication;

public interface OrderService {
    Orders createOrder(Authentication authentication, OrderRequest orderRequest);
    Orders updateOrder(Authentication authentication, OrderRequest orderRequest);
    Orders deleteOrder(Authentication authentication, OrderRequest orderRequest);
    Orders getOrderById(Long id);
    Orders getOrdersByDriverId(Long driverId);
    Orders getOrdersByPassengerId(Long passengerId);

}
