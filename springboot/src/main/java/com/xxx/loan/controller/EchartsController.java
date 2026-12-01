package com.xxx.loan.controller;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xxx.loan.common.Result;
import com.xxx.loan.controller.dto.PieDTO;
import com.xxx.loan.entity.Contract;
import com.xxx.loan.entity.Forms;
import com.xxx.loan.entity.Users;
import com.xxx.loan.service.IContractService;
import com.xxx.loan.service.IFormsService;
import com.xxx.loan.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/echarts")
public class EchartsController {
    @Autowired
    private IFormsService formsService;
    @Autowired
    private UsersService usersService;
    @Autowired
    private IContractService contractService;

    /**
     * 2023年1-12月申请人数
     * @return
     */
    @GetMapping("/bank/bar/{year}")
    public Result get(@PathVariable String year) throws ParseException {
        Map<String,Object> map = new HashMap<>();
        map.put("x", CollUtil.newArrayList("一月", "二月", "三月", "四月", "五月", "六月", "七月","八月","九月","十月","十一月","十二月"));
        List<Forms> list = formsService.list();
//        将String类型转化为Date类型
        int[] values = new int[12];
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat m = new SimpleDateFormat("MM");
        SimpleDateFormat y = new SimpleDateFormat("yyyy");
        for(int i = 0 ;i<list.size();i++){
            Date date = sdf.parse(list.get(i).getTapplicationdate());
            if (y.format(date).equals(year)){
                switch (m.format(date)){
                    case "01":values[0]++;break;
                    case "02":values[1]++;break;
                    case "03":values[2]++;break;
                    case "04":values[3]++;break;
                    case "05":values[4]++;break;
                    case "06":values[5]++;break;
                    case "07":values[6]++;break;
                    case "08":values[7]++;break;
                    case "09":values[8]++;break;
                    case "10":values[9]++;break;
                    case "11":values[10]++;break;
                    case "12":values[11]++;break;
                }
            }

        }
        map.put("y",CollUtil.newArrayList(values[0], values[1], values[2], values[3], values[4], values[5], values[6], values[7], values[8], values[9], values[10], values[11]));
        return Result.success(map);
    }

    /**
     * 合同饼图
     * @return
     */
    @GetMapping("/bank/pie/{year}")
    public Result getBankPie(@PathVariable String year) throws ParseException {
        PieDTO[] pies = new PieDTO[3];
        pies[0] = new PieDTO();
        pies[1] = new PieDTO();
        pies[2] = new PieDTO();
        pies[0].setName("未发放合同");
        pies[1].setName("已发放合同");
        pies[2].setName("合同已签订");
        List<Users> list = usersService.list();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat y = new SimpleDateFormat("yyyy");
        for(int i = 0;i< list.size();i++){
            QueryWrapper<Forms> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("tuid",list.get(i).getUid());
            Forms forms = formsService.getOne(queryWrapper);
            if (forms != null ){
                if (forms.getTbankdate() != null){
                    Date date = sdf.parse(forms.getTbankdate());
                    if(y.format(date).equals(year)){
                        if (list.get(i).getUisapply() == 1){
                            pies[0].setValue(pies[0].getValue() +1);
                        }else if (list.get(i).getUisapply() == 2){
                            pies[1].setValue(pies[1].getValue() +1);
                        }else if (list.get(i).getUisapply() == 3){
                            pies[2].setValue(pies[2].getValue() +1);
                        }
                    }
                }
            }
        }
        return Result.success(pies);
    }

    /**
     * 指定年1-12月合同签订情况
     * @return
     * @throws ParseException
     */
    @GetMapping("/bank/line/{year}")
    public Result getcontract(@PathVariable String year) throws ParseException {
        Map<String,Object> map = new HashMap<>();
        map.put("x", CollUtil.newArrayList("一月", "二月", "三月", "四月", "五月", "六月", "七月","八月","九月","十月","十一月","十二月"));
        List<Contract> list = contractService.list();
        int[] values = new int[12];
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat m = new SimpleDateFormat("MM");
        SimpleDateFormat y = new SimpleDateFormat("yyyy");
        for(int i = 0 ;i<list.size();i++){
            if (list.get(i).getStudate() != null){
                Date date = sdf.parse(list.get(i).getStudate());
                if (y.format(date).equals(year)){
                    switch (m.format(date)){
                        case "01":values[0]++;break;
                        case "02":values[1]++;break;
                        case "03":values[2]++;break;
                        case "04":values[3]++;break;
                        case "05":values[4]++;break;
                        case "06":values[5]++;break;
                        case "07":values[6]++;break;
                        case "08":values[7]++;break;
                        case "09":values[8]++;break;
                        case "10":values[9]++;break;
                        case "11":values[10]++;break;
                        case "12":values[11]++;break;
                    }
                }
            }
        }
        map.put("y",CollUtil.newArrayList(values[0], values[1], values[2], values[3], values[4], values[5], values[6], values[7], values[8], values[9], values[10], values[11]));
        return Result.success(map);
    }

}
