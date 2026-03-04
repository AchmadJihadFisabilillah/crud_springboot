package com.example.crudapp.controller;

import com.example.crudapp.DTO.CreateOrderRequest;
import com.example.crudapp.entity.Orders;
import com.example.crudapp.repository.OrderRepository;
import com.example.crudapp.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderRepository repo;
    private final OrderService service;

    public OrderController(OrderRepository repo, OrderService service) {
        this.repo = repo;
        this.service = service;
    }

    @GetMapping
    public List<Orders> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Orders one(@PathVariable Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @PostMapping
    public Orders create(@RequestBody CreateOrderRequest req) {
        return service.create(req);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}