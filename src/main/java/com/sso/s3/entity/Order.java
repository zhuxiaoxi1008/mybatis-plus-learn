package com.sso.s3.entity;
import java.io.Serializable;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;

@Data
@TableName("t_order")
public class Order  implements Serializable{

    private static final long serialVersionUID = 1L;
    
    private Long id;
    private String name;
    private String description;
    private String content;

    @TableLogic(value = "0", delval = "1")
    private Long deleted = 0L;

    @TableField(fill = FieldFill.INSERT, value = "create_time")
    private LocalDateTime createTime;
    
    @TableField(fill = FieldFill.UPDATE, value = "update_time")
    private LocalDateTime updateTime;

}
