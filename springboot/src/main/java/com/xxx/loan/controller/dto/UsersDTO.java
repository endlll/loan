package com.xxx.loan.controller.dto;

import lombok.Data;

/**
 * 接收前端登录请求的参数
 */
@Data
public class UsersDTO {
    public Integer uid;
    public String uaccount;
    public String upassword;
    public String uname;
    public String uidentity;
    public String token;
    public String uschool;
}
