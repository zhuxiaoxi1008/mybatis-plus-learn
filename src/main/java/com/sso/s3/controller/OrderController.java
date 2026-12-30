package com.sso.s3.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sso.s3.entity.Order;
import com.sso.s3.service.OrderService;

import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("order")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping("save")
    public Boolean save(@RequestBody Order order) {
        return orderService.save(order);
    }

    @GetMapping("list")
    public List<Order> list() {
        return orderService.list();
    }
    
    

}
