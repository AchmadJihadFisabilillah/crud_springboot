package com.example.crudapp.DTO;

import java.util.List;

public class CreateOrderRequest {
    public Long userId;
    public List<Long> productIds;
}