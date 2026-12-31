package com.sso.s3.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.Version;

import lombok.Data;

@Data
@TableName("student")
public class Student implements Serializable{
    private static final long serialVersionUID = 1L;

    private Long id;
    private String name;
    private Integer age;

    @Version
    private Integer version = 0;

    @TableLogic(value = "0", delval = "1")
    private int deleted = 0;

    @TableField(fill = FieldFill.UPDATE, value = "update_time")
    private LocalDateTime updateTime;
    
    @TableField(fill = FieldFill.INSERT, value = "create_time")
    private LocalDateTime createTime;

}
