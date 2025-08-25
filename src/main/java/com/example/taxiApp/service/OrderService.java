package com.example.taxiApp.service;


import com.example.taxiApp.models.dto.request.PassengerOrderRequest;
import com.example.taxiApp.models.dto.response.PassengerOrderResponse;
import com.example.taxiApp.models.entity.Orders;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface OrderService {

    PassengerOrderResponse createOrder(Authentication authentication, PassengerOrderRequest passengerOrderRequest);
    Orders getOrderById(Long id);
    List<PassengerOrderResponse> getAllPassengerOrders(Authentication authentication);
    void cancelOrder(Authentication authentication, Long orderId );


//    Orders getOrdersByDriverId(Long driverId);
//    Orders updateOrder(Authentication authentication, PassengerOrderRequest passengerOrderRequest);
//    Orders deleteOrder(Authentication authentication, PassengerOrderRequest passengerOrderRequest);

}
