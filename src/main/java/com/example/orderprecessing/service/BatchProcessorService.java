package com.example.orderprecessing.service;

import com.example.orderprecessing.entity.OrderRecord;
import com.example.orderprecessing.repository.OrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BatchProcessorService {

    @Autowired
    private OrderRepository repo;

    @Transactional
    public void processBatch(List<OrderRecord> batch) {

        for (OrderRecord order : batch) {

            OrderRecord dbOrder = repo.findById(order.getId()).get();

            dbOrder.setStatus("PROCESSED");

            repo.save(dbOrder);

            // simulate slow processing
            try { Thread.sleep(50); } catch(Exception e){}
        }
    }
}