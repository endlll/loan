package com.xxx.loan.controller.dto;

import lombok.Data;

import java.util.List;

/**
 * 用于接收条件分页查询的参数
 */
@Data
public class UsersPageDTO {
    private Integer pagenum;
    private Integer pagesize;
    private List<Integer> ids;
    private String searchschool;
    private String searchdepartment;
    private String searchmajor;
    private String searchname;
}
