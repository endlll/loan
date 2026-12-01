package com.xxx.loan.service;

import com.xxx.loan.controller.dto.FormsDTO;
import com.xxx.loan.entity.Forms;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author baomidou
 * @since 2023-04-18
 */
public interface IFormsService extends IService<Forms> {

    public Integer audit(FormsDTO formsDTO);
}
