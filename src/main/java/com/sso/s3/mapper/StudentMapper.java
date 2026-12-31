package com.sso.s3.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sso.s3.entity.Student;

@Mapper
public interface StudentMapper extends BaseMapper<Student>{
    
}
