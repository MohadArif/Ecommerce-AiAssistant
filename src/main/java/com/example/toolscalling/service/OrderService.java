package com.example.toolscalling.service;

import com.example.toolscalling.entity.Order;

public interface OrderService {

    void createOrder(Order order);
    Order findOrderById(Long id);

    String chatWithAi(String query);
}
