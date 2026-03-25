package com.example.orderprecessing.service;

import com.example.orderprecessing.entity.OrderRecord;
import com.example.orderprecessing.repository.OrderRepository;
import com.example.orderprecessing.util.BatchUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class OrderOrchestratorService {

    @Autowired
    private ExecutorService executor;

    @Autowired
    private BatchProcessorService processor;

    @Autowired
    private Semaphore dbSemaphore;

    @Autowired
    private OrderRepository repo;

    @Autowired
    private BatchUtil util;

    AtomicInteger counter = new AtomicInteger();

    public void processAll() throws Exception {

        List<OrderRecord> records = repo.findAll();

        List<List<OrderRecord>> batches = util.split(records,100);

        List<Future<?>> futures = new ArrayList<>();

        for(List<OrderRecord> batch : batches){

            futures.add(executor.submit(() -> {

                try {

                    dbSemaphore.acquire();   //  take permit

                    processor.processBatch(batch);

                    counter.addAndGet(batch.size());

                    System.out.println(
                            Thread.currentThread().getName() +
                                    " Processed = " + counter.get()
                    );

                } catch(Exception e){
                    e.printStackTrace();
                }
                finally {
                    dbSemaphore.release();
                }
            }));
        }

        for(Future<?> f : futures){
            f.get();
        }

        System.out.println("ALL COMPLETED");
    }
}