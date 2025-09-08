package com.example.taxiApp.mapping;

import com.example.taxiApp.models.dto.response.OrderResponse;
import com.example.taxiApp.models.entity.Orders;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapping {

    OrderMapping INSTANCE = Mappers.getMapper(OrderMapping.class);

    @Mapping(target = "name", expression = "java(order.getPassenger().getFullName())")
    @Mapping(target = "tariff", expression = "java(order.getTariff().getName())")
    @Mapping(target = "pricePerKm", expression = "java(order.getTariff().getPricePerKm())")
    OrderResponse toDto(Orders order);

    @Mapping(target = "name", expression = "java(order.getPassenger().getFullName())")
    @Mapping(target = "tariff", expression = "java(order.getTariff().getName())")
    @Mapping(target = "pricePerKm", expression = "java(order.getTariff().getPricePerKm())")
    List<OrderResponse>toDtoList(List<Orders> orders);

}
