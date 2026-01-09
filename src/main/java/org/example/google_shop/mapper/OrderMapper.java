package org.example.google_shop.mapper;


import org.example.google_shop.dto.response.OrderResponse;
import org.example.google_shop.dto.response.UserResponse;
import org.example.google_shop.entity.order.Order;
import org.example.google_shop.entity.user.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "product", source = "product")
    @Mapping(target = "user", source = "user")
    OrderResponse toResponse(Order order);

    List<OrderResponse> toResponseList(List<Order> orders);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", expression = "java(user.getFirstName() + \" \" + user.getLastName())")
    @Mapping(target = "phoneNumber", source = "phoneNumber")
    UserResponse userToUserResponse(User user);
}