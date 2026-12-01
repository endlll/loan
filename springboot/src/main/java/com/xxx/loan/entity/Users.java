package com.xxx.loan.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

@Data
@TableName(value = "users")
public class Users {
    @TableId(type = IdType.AUTO)
    private Integer uid;//用户id
    private String uname;//用户姓名
    private String uaccount;//账号
    //@JsonIgnore //忽略该字段，不展示给前端
    private String upassword;//密码
    private String uidentity;//身份
    private String uschool;//学校
    private String udepartment;//学院
    private String umajor;//专业
    private String ustuid;//学号
    private String usex;//性别
    private String utel;//联系方式
    private Integer uisapply;//是否已申请过贷款
    private String avatar;//头像
    private String sign;//电子签名

//    @TableField(exist = false) //设置表中不存在的数据
//    private String test;
}
