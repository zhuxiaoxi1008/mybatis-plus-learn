package com.sso.s3.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sso.s3.assist.SexEnum;

import lombok.Data;

@Data
@TableName("t_user")
public class User implements Serializable{

    private static final long serialVersionUID = 1L;
    
    private Long id;
    private String name;
    private Integer age;
    private String email;
    private SexEnum sex;

    @TableLogic(value = "0", delval = "1")
    private Long deleted = 0L;

    @TableField(exist = false)   // ★ 告诉 MP：表里没这个列，别参与 SQL
    private Integer sexValue;
    
    public Integer getSexValue() {
        return sex == null ? null : sex.getCode();
    }

    @TableField(fill = FieldFill.UPDATE, value = "update_time")
    private LocalDateTime updateTime;

    @TableField(fill = FieldFill.INSERT, value = "create_time")
    private LocalDateTime createTime;
}
