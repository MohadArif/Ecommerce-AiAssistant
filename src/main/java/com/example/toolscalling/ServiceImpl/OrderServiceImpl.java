package com.example.toolscalling.ServiceImpl;

import com.example.toolscalling.entity.Order;
import com.example.toolscalling.repository.OrderRepository;
import com.example.toolscalling.service.OrderService;
import com.example.toolscalling.tools.OrderStatusTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Date;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ChatClient chatClient;
    private final OrderStatusTool orderStatusTool;

    public OrderServiceImpl(OrderRepository orderRepository, ChatClient chatClient, OrderStatusTool orderStatusTool) {
        this.orderRepository = orderRepository;
        this.chatClient = chatClient;
        this.orderStatusTool = orderStatusTool;
    }


    @Override
    public void createOrder(Order order) {

        Order order1 = Order.builder()
                .date(LocalDate.now())
                .productName(order.getProductName())
                .status(order.getStatus())
                .build();
        orderRepository.save(order1);
    }

    @Override
    public Order findOrderById(Long id) {
        return orderRepository.findById(id).orElseThrow(()-> new RuntimeException("order not found!!"));
    }

    @Override
    public String chatWithAi(String query) {

        return chatClient.prompt()
                .user(query)
                .tools(orderStatusTool)
                .call()
                .content();
    }
}
