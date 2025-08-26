package com.example.taxiApp.service.impl;

import com.example.taxiApp.dao.OrderRepository;
import com.example.taxiApp.dao.UserRepository;
import com.example.taxiApp.models.dto.response.OrderForDriverResponse;
import com.example.taxiApp.models.entity.Orders;
import com.example.taxiApp.models.entity.Users;
import com.example.taxiApp.models.enums.OrderStatus;
import com.example.taxiApp.models.enums.Role;
import com.example.taxiApp.service.DriverService;
import com.example.taxiApp.service.OrderService;
import com.example.taxiApp.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DriverServiceImpl implements DriverService {

    private final UserService userService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final OrderService orderService;

    @Override
    public String updateLocation(Authentication authentication, String location) {
//        Optional<Users> user = Optional.ofNullable(userService.getUserByEmail(authentication.getName()));
        Users user = (Users) userService.getUserByEmail(authentication.getName());

        if (user.getRole().equals(Role.ROLE_DRIVER)) {
            user.setLocation(location);
            userRepository.save(user);
            return String.format("Successfully updated location: %s", location);
        }else {
            throw new IllegalArgumentException("user does not have role ROLE_DRIVER");
        }
    }

    @Transactional
    @Override
    public List<OrderForDriverResponse> getOrders(Authentication authentication) {
//        Optional<Users> user = Optional.ofNullable(userService.getUserByEmail(authentication.getName()));
        Users user = (Users) userService.getUserByEmail(authentication.getName());
        List<Orders> orders = orderRepository.findAll();
        List<OrderForDriverResponse> orders1 = new ArrayList<>();
        orders.forEach(order -> {
            if (orderService.calculateDistance(order.getStartLocation(),user.getLocation()) <= 5 && order.getStatus().equals(OrderStatus.NEW)) {
                orders1.add(new OrderForDriverResponse(
                        order.getId(),
                        order.getPassenger().getFullName(),
                        order.getStartLocation(),
                        order.getEndLocation(),
                        order.getTariff(),
                        order.getPrice()
                ));
            }
        });
        return orders1;
    }

    @Transactional
    @Override
    public String acceptOrder(Authentication authentication,Long orderId) {
//        Optional<Users> user = Optional.ofNullable(userService.getUserByEmail(authentication.getName()));
//        Optional<Orders> order = orderRepository.findById(orderId);
        Orders order = (Orders) orderRepository.findById(orderId).orElseThrow(
                () -> new EntityNotFoundException("Order not found")
        );
        Users user = (Users) userService.getUserByEmail(authentication.getName());

        if (order.getStatus().equals(OrderStatus.COMPLETED)) {
            throw new IllegalArgumentException("order is COMPLETED");

        }else if(order.getStatus().equals(OrderStatus.CANCELED)) {
            throw new IllegalArgumentException("order is CANCELED");

        }else {
            order.setDriver(user);
            order.setStatus(OrderStatus.ACCEPTED);
            order.setUpdatedAt(LocalDateTime.now());
            orderRepository.save(order);
            return String.format("Order: %s accepted ", order.getId());
        }

    }

    @Transactional
    @Override
    public String startOrder(Authentication authentication, Long orderId) {
//        Optional<Users> user = Optional.ofNullable(userService.getUserByEmail(authentication.getName()));
//        Optional<Orders> order = orderRepository.findById(orderId);
        Users user = (Users) userService.getUserByEmail(authentication.getName());
        Orders order = (Orders) orderRepository.findById(orderId).orElseThrow(
                () -> new EntityNotFoundException("Order not found")
        );

        if (!order.getDriver().equals(user)) {
            throw new IllegalArgumentException("this order is not for this driver");

        }else if(!order.getStatus().equals(OrderStatus.ACCEPTED)){
            throw new IllegalArgumentException("this order is not accepted");

        }else{
            order.setStatus(OrderStatus.IN_PROGRESS);
            order.setUpdatedAt(LocalDateTime.now());
            orderRepository.save(order);
            return String.format("Order: %s started ", order.getId());
        }

    }

    @Transactional
    @Override
    public String completeOrder(Authentication authentication, Long orderId) {
//        Optional<Users> user = Optional.ofNullable(userService.getUserByEmail(authentication.getName()));
//        Optional<Orders> order = orderRepository.findById(orderId);
        Users user = (Users) userService.getUserByEmail(authentication.getName());
        Orders order = (Orders) orderRepository.findById(orderId).orElseThrow(
                () -> new EntityNotFoundException("Order not found")
        );

        if (!order.getDriver().equals(user)){
            throw new IllegalArgumentException("this order is not for this driver");

        }else if (!order.getStatus().equals(OrderStatus.IN_PROGRESS)){
            throw new IllegalArgumentException("this order is not started");
        }else{
            order.setStatus(OrderStatus.COMPLETED);
            order.setUpdatedAt(LocalDateTime.now());
            orderRepository.save(order);
            return String.format("Order: %s completed ", order.getId());
        }
    }


}
