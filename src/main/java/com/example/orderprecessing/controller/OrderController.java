package com.example.orderprecessing.controller;

import com.example.orderprecessing.service.OrderOrchestratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class OrderController {

    @Autowired
    private OrderOrchestratorService service;

    @GetMapping("/start")
    public String start() throws Exception {

        service.processAll();

        return "Processing Started";
    }
}