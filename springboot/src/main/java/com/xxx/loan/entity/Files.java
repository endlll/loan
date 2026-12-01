package com.xxx.loan.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data
public class Files {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private Integer uid;
    private String name;
    private String type;
    private Long size;
    private String url;
    private Boolean isdelete;
    private Boolean enable;
    private String md5;
    private String uuid;
}
