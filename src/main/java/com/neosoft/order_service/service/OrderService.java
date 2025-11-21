package com.neosoft.order_service.service;

import com.neosoft.order_service.entity.Order;
import com.neosoft.order_service.model.OrderDto;
import com.neosoft.order_service.model.OrderResponse;

import java.util.List;

public interface OrderService {
    Order createOrder(OrderDto dto);

    List<OrderResponse> getAllOrders();
}
