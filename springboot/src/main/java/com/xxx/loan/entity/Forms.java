package com.xxx.loan.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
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
  @ApiModel(value = "Forms对象", description = "")
public class Forms implements Serializable {

    private static final long serialVersionUID = 1L;

      @ApiModelProperty("申请表id")
        @TableId(value = "tid", type = IdType.AUTO)
      private Integer tid;

      @ApiModelProperty("所属申请人id")
      private Integer tuid;

      @ApiModelProperty("申请人姓名")
      private String tname;

      @ApiModelProperty("性别")
      private String tsex;

      @ApiModelProperty("班级")
      private String tclass;

//      @JsonFormat(pattern = "yyyy-MM-dd")
      @ApiModelProperty("出生日期")
      private String tbirthday;

      @ApiModelProperty("院系")
      private String tdepartment;

      @ApiModelProperty("专业")
      private String tmajor;

      @ApiModelProperty("学历")
      private String tdegree;

      @ApiModelProperty("学制")
      private String tsystem;

      @ApiModelProperty("民族")
      private String tnationality;

      @ApiModelProperty("籍贯")
      private String torign;

      @ApiModelProperty("政治面貌")
      private String tpoliticalstatus;

      @ApiModelProperty("身份证号")
      private String tidcard;

      @ApiModelProperty("家庭地址")
      private String taddress;

      @ApiModelProperty("邮编")
      private Integer tzip;

      @ApiModelProperty("申请人联系电话")
      private String ttel;

      @ApiModelProperty("家庭人均年收入")
      private Double tyearincome;

      @ApiModelProperty("家庭人均月收入")
      private Double tmonthincome;

      @ApiModelProperty("已认定困难生等级")
      private String tdifficultlevel;

//      @JsonFormat(pattern = "yyyy-MM-dd")
      @ApiModelProperty("申请日期")
      private String tapplicationdate;

      @ApiModelProperty("期限")
      private Integer tdeadline;

      @ApiModelProperty("申请金额")
      private Double tapplicationamount;

      @ApiModelProperty("金额大写")
      private String tamountcapital;

//      @JsonFormat(pattern = "yyyy-MM-dd")
      @ApiModelProperty("到期日")
      private String tmaturitydate;

      @ApiModelProperty("申请理由")
      private String treason;

      @ApiModelProperty("学校意见（默认为0，表示未审核，1通过，2驳回）")
      private String tschoolopinion;

      @ApiModelProperty("学校负责人")
      private String tschoolcharge;

//      @JsonFormat(pattern = "yyyy-MM-dd")
      @ApiModelProperty("学校操作日期")
      private String tschooldate;

      @ApiModelProperty("银行意见（默认为0，表示未审核，1通过，2驳回）")
      private String tbankopinion;

      @ApiModelProperty("银行负责人")
      private String tbankcharge;

//      @JsonFormat(pattern = "yyyy-MM-dd")
      @ApiModelProperty("银行操作日期")
      private String tbankdate;


}
