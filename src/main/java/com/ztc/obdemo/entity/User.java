package com.ztc.obdemo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.util.Date;

@Data
@TableName("T_USER")
public class User {

    @TableId(value = "ID", type = IdType.INPUT)
    private Long id;

    @TableField("USER_NAME")
    private String userName;

    @TableField("EMAIL")
    private String email;

    @TableField("PHONE")
    private String phone;

    @TableField("AGE")
    private Integer age;

    @TableField("STATUS")
    private Integer status;

    @TableField(value = "CREATED_AT", fill = FieldFill.INSERT)
    private Date createdAt;

    @TableField(value = "UPDATED_AT", fill = FieldFill.INSERT_UPDATE)
    private Date updatedAt;
}