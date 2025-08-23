package com.example.taxiApp.service;


import com.example.taxiApp.models.dto.request.OrderRequest;
import com.example.taxiApp.models.dto.response.PassengerOrderResponse;
import com.example.taxiApp.models.entity.Orders;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface OrderService {
    Orders createOrder(Authentication authentication, OrderRequest orderRequest);
    Orders updateOrder(Authentication authentication, OrderRequest orderRequest);
    Orders deleteOrder(Authentication authentication, OrderRequest orderRequest);
    Orders getOrderById(Long id);
    Orders getOrdersByDriverId(Long driverId);
    List<PassengerOrderResponse> getAllPassengerOrders(Authentication authentication);
    void cancelOrder(Authentication authentication, Long orderId );

}
