package com.xxx.loan.mapper;

import com.xxx.loan.entity.Forms;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author baomidou
 * @since 2023-04-18
 */
@Mapper
public interface FormsMapper extends BaseMapper<Forms> {

    int schoolaudit(Integer tid,String topinion,String name,String date);//学校审核
    int bankaudit(Integer tid,String topinion,String name,String date);//银行审核
}
