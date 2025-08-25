package com.example.taxiApp.service.impl;

import com.example.taxiApp.dao.OrderRepository;
import com.example.taxiApp.models.dto.request.PassengerOrderRequest;
import com.example.taxiApp.models.dto.response.PassengerOrderResponse;
import com.example.taxiApp.models.entity.Orders;
import com.example.taxiApp.models.entity.Tariff;
import com.example.taxiApp.models.entity.Users;
import com.example.taxiApp.models.enums.OrderStatus;
import com.example.taxiApp.models.enums.Role;
import com.example.taxiApp.service.OrderService;
import com.example.taxiApp.service.TariffService;
import com.example.taxiApp.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor

public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserService userService;
    private final TariffService tariffService;


    @Transactional
    @Override
    public PassengerOrderResponse createOrder(Authentication authentication, PassengerOrderRequest passengerOrderRequest) {
        // Проверяем аутентификацию
        if (authentication == null || authentication.getName() == null) {
            throw new AuthenticationCredentialsNotFoundException("User not authenticated");
        }

        // Получаем тариф
        Tariff tariff = tariffService.getTariffByName(passengerOrderRequest.getTariffName());
        if (tariff == null) {
            //TODO
//            throw new TariffNotFoundException("Tariff does not exist");
            throw new EntityNotFoundException(String.format("Tariff %s not found", passengerOrderRequest.getTariffName()));
        }

        String start = passengerOrderRequest.getStartLocation();
        String end = passengerOrderRequest.getEndLocation();

        double distance = calculateDistance(start, end);
        if (distance <= 0) {
            throw new RuntimeException("Distance must be positive");
        }

        BigDecimal finalPrice = tariff.getPricePerKm()
                .multiply(BigDecimal.valueOf(distance))
                .setScale(0, RoundingMode.HALF_UP);

        Users passenger = userService.getUserByEmail(authentication.getName());
        if (passenger == null) {
//            throw new UserNotFoundException("User not found");
            throw new RuntimeException("User not found");
        }

        Orders order = new Orders();
        order.setPassenger(passenger);
        order.setStartLocation(start);
        order.setEndLocation(end);
        order.setTariff(tariff);
        order.setCreatedAt(Instant.now());
        order.setDistanceKm(distance);
        order.setPrice(finalPrice);
        order.setStatus(OrderStatus.NEW);
        order = orderRepository.save(order);

        return new PassengerOrderResponse(
                order.getId(),
                order.getPassenger().getUsername(),
                order.getStartLocation(),
                order.getEndLocation(),
                order.getDistanceKm(),
                order.getTariff().getName(),
                order.getPrice(),
                order.getStatus(),
                order.getCreatedAt()
        );
    }



    @Override
    public Orders getOrderById(Long id) {
        return orderRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Order not found")
        );
    }



    @Override
    public List<PassengerOrderResponse> getAllPassengerOrders(Authentication authentication) {
        Users passenger = userService.getUserByEmail(authentication.getName());
        List<PassengerOrderResponse> passengerOrders = new ArrayList<>();
        if (passenger.getRole() == Role.ROLE_PASSENGER) {
            List<Orders> orders = orderRepository.getAllByPassenger(passenger);
            orders.stream().forEach(order -> {
                passengerOrders.add(new PassengerOrderResponse(
                        order.getId(),
                        order.getPassenger().getFullName(),
                        order.getStartLocation(),
                        order.getEndLocation(),
                        order.getDistanceKm(),
                        order.getTariff().getName(),
                        order.getPrice(),
                        order.getStatus(),
                        order.getCreatedAt()
                ));
            });
            return passengerOrders;
        }else{
            throw new RuntimeException("Driver does not exist");
        }
    }

    @Override
    public void cancelOrder(Authentication authentication, Long orderId) {
        Users user = userService.getUserByEmail(authentication.getName());
        Orders order = getOrderById(orderId);
        if (order.getPassenger() == user && order.getStatus() == OrderStatus.NEW) {
            order.setStatus(OrderStatus.CANCELED);
            orderRepository.save(order);
        }else {
            throw new EntityNotFoundException(String.format("Order with id %s not found", orderId));
        }
    }


    //    @Override
//    public Orders updateOrder(Authentication authentication, PassengerOrderRequest passengerOrderRequest) {
//        return null;
//    }
//
//    @Override
//    public Orders deleteOrder(Authentication authentication, PassengerOrderRequest passengerOrderRequest) {
//        return null;
//    }

    //    @Override
//    public Orders getOrdersByDriverId(Long driverId) {
//        Users driver = userService.getUserById(driverId);
//        if (driver.getRole() == Role.ROLE_DRIVER) {
//            return orderRepository.getOrdersByDriver(driver);
//        }else{
//            throw new RuntimeException("Driver does not exist");
//        }
//    }



    public double calculateDistance(String start1, String end1) {


//    String startLocation = start1;
//    String endLocation = end1;

    String[] start = start1.split(",");
    String[] end = end1.split(",");

    double lat1 = Double.parseDouble(start[0].trim());
    double lon1 = Double.parseDouble(start[1].trim());

    double lat2 = Double.parseDouble(end[0].trim());
    double lon2 = Double.parseDouble(end[1].trim());
     final double EARTH_RADIUS = 6371.0088;
    // Переводим градусы в радианы
    double lat1Rad = Math.toRadians(lat1);
    double lon1Rad = Math.toRadians(lon1);
    double lat2Rad = Math.toRadians(lat2);
    double lon2Rad = Math.toRadians(lon2);

    // Разница координат
    double deltaLat = lat2Rad - lat1Rad;
    double deltaLon = lon2Rad - lon1Rad;

    // Формула Haversine
    double a = Math.pow(Math.sin(deltaLat / 2), 2)
            + Math.cos(lat1Rad) * Math.cos(lat2Rad) * Math.pow(Math.sin(deltaLon / 2), 2);

    double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

    // Расстояние
    return EARTH_RADIUS * c;
}
}