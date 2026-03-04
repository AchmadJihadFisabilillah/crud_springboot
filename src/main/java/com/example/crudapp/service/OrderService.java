package com.example.crudapp.service;

import com.example.crudapp.DTO.CreateOrderRequest;
import com.example.crudapp.entity.Orders;
import com.example.crudapp.entity.Product;
import com.example.crudapp.entity.User;
import com.example.crudapp.repository.OrderRepository;
import com.example.crudapp.repository.ProductRepository;
import com.example.crudapp.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.HashSet;

@Service
public class OrderService {
    private final OrderRepository orderRepo;
    private final UserRepository userRepo;
    private final ProductRepository productRepo;

    public OrderService(OrderRepository orderRepo, UserRepository userRepo, ProductRepository productRepo) {
        this.orderRepo = orderRepo;
        this.userRepo = userRepo;
        this.productRepo = productRepo;
    }

    public Orders create(CreateOrderRequest req) {
        User user = userRepo.findById(req.userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        var products = new HashSet<Product>(productRepo.findAllById(req.productIds));
        if (products.isEmpty())
            throw new RuntimeException("Products not found");

        Orders order = new Orders();
        order.setUser(user);
        order.setProducts(products);

        return orderRepo.save(order);
    }
}