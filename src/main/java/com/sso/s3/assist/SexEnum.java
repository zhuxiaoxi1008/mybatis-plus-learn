package com.sso.s3.assist;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SexEnum {
    WOMAN(0,"女"),
    MAN(1, "男");

    @EnumValue
    private Integer code;

    @JsonValue
    private String desc;

    
}
