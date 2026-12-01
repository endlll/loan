package com.xxx.loan.controller.dto;

import lombok.Data;

/**
 * 审核时接收参数
 */
@Data
public class FormsDTO {
    private Integer tid;
    private String topinion;
    private String name;
    private String identity;
    private String date;
}
