package com.example.taxiApp.service.impl;

import com.example.taxiApp.dao.OrderRepository;
import com.example.taxiApp.models.dto.request.OrderRequest;
import com.example.taxiApp.models.dto.response.PassengerOrderResponse;
import com.example.taxiApp.models.entity.Orders;
import com.example.taxiApp.models.entity.Tariff;
import com.example.taxiApp.models.entity.Users;
import com.example.taxiApp.models.enums.OrderStatus;
import com.example.taxiApp.models.enums.Role;
import com.example.taxiApp.service.OrderService;
import com.example.taxiApp.service.TariffService;
import com.example.taxiApp.service.UserService;
import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.math.BigDecimal;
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
    public Orders createOrder(Authentication authentication, OrderRequest orderRequest) {

        final Optional<Tariff> tariff = Optional.ofNullable(tariffService.getTariffByName(orderRequest.getTariffName()));
        if (tariff.isEmpty()) {
            throw new RuntimeException("Tariff does not exist");
        }
        double distance = calculateDistance(orderRequest.getStartLocation(), orderRequest.getEndLocation());
        BigDecimal finalPrice = tariff.get().getPricePerKm().multiply(BigDecimal.valueOf(distance)).setScale(0, BigDecimal.ROUND_HALF_UP);

//        BigDecimal price = tariff.get().getPricePerKm();
//        BigDecimal distanceDB = BigDecimal.valueOf(distance);
//
//        BigDecimal finalPrice = price.multiply(distanceDB);
//        BigDecimal finalPriceRoundUp = finalPrice.setScale(2, BigDecimal.ROUND_HALF_UP);

        Orders order = new Orders();
        order.setPassenger(userService.getUserByEmail(authentication.getName()));
        order.setStartLocation(orderRequest.getStartLocation());
        order.setEndLocation(orderRequest.getEndLocation());
        order.setTariff(tariff.get());
        order.setCreatedAt(Instant.now());
        order.setDistanceKm(distance);
        order.setPrice(finalPrice);
        order.setStatus(OrderStatus.NEW);
        System.out.println(order);
        return orderRepository.save(order);
    }

    @Override
    public Orders updateOrder(Authentication authentication, OrderRequest orderRequest) {
        return null;
    }

    @Override
    public Orders deleteOrder(Authentication authentication, OrderRequest orderRequest) {
        return null;
    }

    @Override
    public Orders getOrderById(Long id) {
        return orderRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Order not found")
        );
    }

    @Override
    public Orders getOrdersByDriverId(Long driverId) {
        Users driver = userService.getUserById(driverId);
        if (driver.getRole() == Role.ROLE_DRIVER) {
            return orderRepository.getOrdersByDriver(driver);
        }else{
            throw new RuntimeException("Driver does not exist");
        }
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
            throw new RuntimeException("Order not found");
        }
    }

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