package com.sso.s3.service.impl;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.spring.repository.CrudRepository;
import com.sso.s3.entity.User;
import com.sso.s3.mapper.UserMapper;
import com.sso.s3.service.UserService;

@Service
public class UserServiceImpl extends CrudRepository<UserMapper, User> implements UserService {


}
