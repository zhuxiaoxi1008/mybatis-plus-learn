package com.sso.s3.service.impl;

import org.springframework.stereotype.Service;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.spring.repository.CrudRepository;
import com.sso.s3.entity.Order;
import com.sso.s3.mapper.OrderMapper;
import com.sso.s3.service.OrderService;

@Service
@DS("slave")
public class OrderServiceImpl extends CrudRepository<OrderMapper, Order> implements OrderService {
    //TODO

}
