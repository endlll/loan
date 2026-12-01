package com.xxx.loan.service.impl;

import com.xxx.loan.controller.dto.FormsDTO;
import com.xxx.loan.entity.Forms;
import com.xxx.loan.mapper.FormsMapper;
import com.xxx.loan.service.IFormsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author baomidou
 * @since 2023-04-18
 */
@Service
public class FormsServiceImpl extends ServiceImpl<FormsMapper, Forms> implements IFormsService {
    @Autowired
    private FormsMapper formsMapper;

    @Override
    public Integer audit(FormsDTO formsDTO) {
        if (formsDTO.getIdentity().equals("学校")){
            return formsMapper.schoolaudit(formsDTO.getTid(),formsDTO.getTopinion(),formsDTO.getName(),formsDTO.getDate());
        }else {
            return formsMapper.bankaudit(formsDTO.getTid(),formsDTO.getTopinion(),formsDTO.getName(),formsDTO.getDate());
        }
    }
}
