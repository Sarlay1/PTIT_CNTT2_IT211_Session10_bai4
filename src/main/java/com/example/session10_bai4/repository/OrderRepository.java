package com.example.session10_bai4.repository;

import com.example.session10_bai4.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository
        extends JpaRepository<Order, Long> {
}