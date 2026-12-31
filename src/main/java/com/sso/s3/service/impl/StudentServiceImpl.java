package com.sso.s3.service.impl;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.spring.repository.CrudRepository;
import com.sso.s3.entity.Student;
import com.sso.s3.mapper.StudentMapper;
import com.sso.s3.service.StudentService;

@Service
public class StudentServiceImpl extends CrudRepository<StudentMapper, Student> implements StudentService {

}
