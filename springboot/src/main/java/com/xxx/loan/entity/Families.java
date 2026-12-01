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
 * @since 2023-04-18
 */
@Data
  @ApiModel(value = "Families对象", description = "")
public class Families implements Serializable {

    private static final long serialVersionUID = 1L;

      @ApiModelProperty("家庭成员id")
        @TableId(value = "fid", type = IdType.AUTO)
      private Integer fid;

      @ApiModelProperty("所属申请人id")
      private Integer fuid;

      @ApiModelProperty("家庭成员姓名")
      private String fname;

      @ApiModelProperty("称谓")
      private String fappellation;

      @ApiModelProperty("年龄")
      private Integer fage;

      @ApiModelProperty("工作单位")
      private String fworkplace;

      @ApiModelProperty("联系电话")
      private String ftel;


}
