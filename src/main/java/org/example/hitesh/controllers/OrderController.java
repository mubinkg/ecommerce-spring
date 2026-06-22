package org.example.hitesh.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.hitesh.dto.OrderRequest;
import org.example.hitesh.entities.Order;
import org.example.hitesh.services.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public Order createOrder(@Valid @RequestBody OrderRequest orderRequest){
        return orderService.createOrder(orderRequest);
    }

    @GetMapping
    public List<Order> getOrders(){
        return orderService.getOrders();
    }
}
