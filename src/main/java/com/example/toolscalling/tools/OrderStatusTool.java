package com.example.toolscalling.tools;

import com.example.toolscalling.repository.OrderRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class OrderStatusTool {

    private final OrderRepository orderRepository;

    public OrderStatusTool(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Tool(
            name = "getOrderStatus",
            description = "get the latest order details by order id"
    )
    public String getOrderStatus(
     @ToolParam(description = "Unique order id") Long id
    ){
       return orderRepository.findById(id).map(order -> String.format("Product: %s,OrderDate: %s,OrderStatus: %s",
               order.getProductName(),
               order.getDate(),
               order.getStatus()
               )).orElse("order not found by id : "+id);
    }
}
