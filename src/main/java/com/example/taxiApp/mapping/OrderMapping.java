package com.example.taxiApp.mapping;

import com.example.taxiApp.models.dto.response.OrderResponse;
import com.example.taxiApp.models.entity.Orders;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface OrderMapping {

    OrderMapping INSTANCE = Mappers.getMapper(OrderMapping.class);

    @Mapping(target = "name", expression = "java(order.getPassenger().getFullName())") // имя берём из пассажира
    @Mapping(target = "tariff", expression = "java(order.getTariff().getName())")  // строковое название тарифа
    @Mapping(target = "pricePerKm", expression = "java(order.getTariff().getPricePerKm())") // цена за км из тарифа
    OrderResponse toDto(Orders order);



}
