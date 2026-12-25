package com.sso.s3.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sso.s3.entity.User;

@Mapper
public interface UserMapper extends BaseMapper<User> {

}
