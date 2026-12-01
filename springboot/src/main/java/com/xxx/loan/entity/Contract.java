package com.xxx.loan.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 *
 * </p>
 *
 * @author baomidou
 * @since 2023-05-12
 */
@Data
  @ApiModel(value = "Contract对象", description = "")
public class Contract implements Serializable {

    private static final long serialVersionUID = 1L;

      @TableId(value = "id", type = IdType.AUTO)
      private Integer id;

      @ApiModelProperty("学生id")
      private Integer stuid;

      @ApiModelProperty("银行id")
      private Integer bankid;

      @ApiModelProperty("学生签名")
      private String stusign;

      @ApiModelProperty("银行签名")
      private String banksign;

      @ApiModelProperty("账户户名")
      private String name;

      @ApiModelProperty("账户")
      private String account;

      @ApiModelProperty("开户行")
      private String bank;

      @ApiModelProperty("身份证号")
      private String idcard;

      @ApiModelProperty("学生通讯地址")
      private String stuaddress;

      @ApiModelProperty("学生邮编")
      private String stuzip;

      @ApiModelProperty("学生联系电话")
      private String stutel;

      @ApiModelProperty("学生签约日期")
      private String studate;

      @ApiModelProperty("银行注册地址")
      private String bankaddress;

      @ApiModelProperty("银行邮编")
      private String bankzip;

      @ApiModelProperty("银行联系电话")
      private String banktel;

      @ApiModelProperty("银行签约日期")
      private String bankdate;

      @ApiModelProperty("贷款金额")
      private Double amount;
}
