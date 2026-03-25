package com.example.orderprecessing.repository;

import com.example.orderprecessing.entity.OrderRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository
        extends JpaRepository<OrderRecord, Long> {
}
