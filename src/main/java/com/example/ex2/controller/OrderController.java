package com.example.ex2.controller;

import com.example.ex2.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/cancel")
    public String cancelOrder() {
        orderService.cancelOrder(1L);
        return "result";
    }
}
