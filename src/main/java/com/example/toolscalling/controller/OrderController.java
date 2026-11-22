package com.example.toolscalling.controller;

import com.example.toolscalling.entity.Order;
import com.example.toolscalling.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/save")
    @ResponseStatus(HttpStatus.CREATED)
    public void createOrder(@RequestBody Order order){
        orderService.createOrder(order);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Order findOrderById(@PathVariable("id") Long id){
        return orderService.findOrderById(id);
    }


    @GetMapping("/chat")
    @ResponseStatus(HttpStatus.OK)
    public String chatwithAssistant(@RequestParam String query){
        return orderService.chatWithAi(query);
    }
}
