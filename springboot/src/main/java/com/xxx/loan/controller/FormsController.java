package com.xxx.loan.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xxx.loan.common.Constants;
import com.xxx.loan.common.Result;
import com.xxx.loan.controller.dto.FormsDTO;
import com.xxx.loan.entity.Forms;
import com.xxx.loan.service.IFormsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author baomidou
 * @since 2023-04-18
 */
@RestController
@RequestMapping("/forms")
public class FormsController {
    @Autowired
    private IFormsService formsService;

    /**
     * 新增和更新接口
     * @param forms
     * @return
     */
    @PostMapping
    public Result save(@RequestBody Forms forms){
        return Result.success(formsService.saveOrUpdate(forms));
    }

    /**
     * 根据申请人id查询申请表
     * @param uid
     * @return
     */
    @GetMapping("/{uid}")
    public Result findByUid(@PathVariable Integer uid){
        QueryWrapper<Forms> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("tuid",uid);
        Forms one = formsService.getOne(queryWrapper);
//        System.out.println("输出："+one.getTbirthday().getClass());
        if(one != null)
            return Result.success(one);
        else
            return Result.error(Constants.CODE_600 ,"未查询到数据！");
    }

    /**
     * 查询所有申请表
     * @return
     */
    @GetMapping
    public Result findAll(){
        return Result.success(formsService.list());
    }

    /**
     * 查询通过学校审核的申请表
     * @return
     */
    @GetMapping("/bank")
    public Result findAuditOne(){
        QueryWrapper<Forms> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("tschoolopinion","1");
        return Result.success(formsService.list(queryWrapper));
    }

    /**
     * 查询通过学校和银行审核的申请表
     * @return
     */
    @GetMapping("/contract")
    public Result findContract(){
        QueryWrapper<Forms> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("tschoolopinion","1");
        queryWrapper.eq("tbankopinion","1");
        return Result.success(formsService.list(queryWrapper));
    }

    /**
     * 审核接口，根据参数identity来判断是学校审核还是银行审核
     * @param formsDTO
     * @return
     */
    @PutMapping
    public Result update(@RequestBody FormsDTO formsDTO){
//        return Result.success(formsService.audit(formsDTO));
        formsService.audit(formsDTO);
        return Result.success();
    }

    /**
     * 通过学生id删除
     * @param tuid
     * @return
     */
    @DeleteMapping("/{tuid}")
    public Result del(@PathVariable Integer tuid){
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("tuid",tuid);
        return Result.success(formsService.remove(queryWrapper));
    }
}

