package com.example.crudapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.crudapp.entity.Orders;

public interface OrderRepository extends JpaRepository<Orders, Long> {

}