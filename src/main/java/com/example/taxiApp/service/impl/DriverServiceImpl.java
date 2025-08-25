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
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DriverServiceImpl implements DriverService {

    private final UserService userService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    @Override
    public String updateLocation(Authentication authentication, String location) {
        Optional<Users> user = Optional.ofNullable(userService.getUserByEmail(authentication.getName()));
        if (user.get().getRole().equals(Role.ROLE_DRIVER)) {
            user.get().setLocation(location);
            userRepository.save(user.get());
            return String.format("Successfully updated location: %s", location);
        }else {
            //TODO
            throw new RuntimeException("error");
        }
    }

    @Transactional
    @Override
    public List<OrderForDriverResponse> getOrders(Authentication authentication) {
        Optional<Users> user = Optional.ofNullable(userService.getUserByEmail(authentication.getName()));
        List<Orders> orders = orderRepository.findAll();

        List<OrderForDriverResponse> orders1 = new ArrayList<>();
        orders.forEach(order -> {
            if (calculateDistance(order.getStartLocation(),user.get().getLocation()) <= 1){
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
        Optional<Users> user = Optional.ofNullable(userService.getUserByEmail(authentication.getName()));
        Optional<Orders> order = orderRepository.findById(orderId);

        //TODO
        if (order.get().getDriver() == null &&
            !order.get().getStatus().equals(OrderStatus.CANCELED)&&!order.get().getStatus().equals(OrderStatus.COMPLETED)) {

            order.get().setDriver(user.get());
            order.get().setStatus(OrderStatus.ACCEPTED);
            order.get().setUpdatedAt(Instant.now());
            orderRepository.save(order.get());
            return String.format("Order: %s accepted ", order.get().getId());
        }else {
            throw new RuntimeException("error");
        }

    }

    @Transactional
    @Override
    public String startOrder(Authentication authentication, Long orderId) {
        Optional<Users> user = Optional.ofNullable(userService.getUserByEmail(authentication.getName()));
        Optional<Orders> order = orderRepository.findById(orderId);

        //TODO
        if (order.get().getDriver().equals(user.get())&& order.get().getStatus().equals(OrderStatus.ACCEPTED)){
            order.get().setStatus(OrderStatus.IN_PROGRESS);
            order.get().setUpdatedAt(Instant.now());
            orderRepository.save(order.get());
            return String.format("Order: %s started ", order.get().getId());
        }else{
            return String.format("Order: %s not accept ", order.get().getId());
        }

    }

    @Transactional
    @Override
    public String completeOrder(Authentication authentication, Long orderId) {
        Optional<Users> user = Optional.ofNullable(userService.getUserByEmail(authentication.getName()));
        Optional<Orders> order = orderRepository.findById(orderId);

        //TODO
        if (order.get().getDriver().equals(user.get())&& order.get().getStatus().equals(OrderStatus.IN_PROGRESS)) {
            order.get().setStatus(OrderStatus.COMPLETED);
            order.get().setUpdatedAt(Instant.now());
            orderRepository.save(order.get());
            return String.format("Order: %s completed ", order.get().getId());
        }else{
            return String.format("Order: %s not started ", order.get().getId());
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
