package com.xxx.loan.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xxx.loan.common.Result;
import com.xxx.loan.entity.Families;
import com.xxx.loan.service.IFamiliesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author baomidou
 * @since 2023-04-18
 */
@RestController
@RequestMapping("/families")
public class FamiliesController {
    @Autowired
    private IFamiliesService familiesService;

    /**
     * 新增和更新接口
     * @param families
     * @return
     */
    @PostMapping
    public Result saveBatch(@RequestBody List<Families> families){
        QueryWrapper<Families> familiesQueryWrapper = new QueryWrapper<>();
        familiesQueryWrapper.eq("fuid",families.get(0).getFuid());
        familiesService.remove(familiesQueryWrapper);
        if(!families.get(0).getFname().equals("")){
            familiesService.saveOrUpdateBatch(families);
        }
        return Result.success();
    }

    /**
     * 通过用户id查询
     * @param uid
     * @return
     */
    @GetMapping("/{uid}")
    public Result findByUid(@PathVariable Integer uid){
        QueryWrapper<Families> familiesQueryWrapper = new QueryWrapper<>();
        familiesQueryWrapper.eq("fuid",uid);
        return Result.success(familiesService.list(familiesQueryWrapper));
    }

    /**
     * 更新families对象数组接口
     * @param families
     * @return
     */
    @PutMapping
    public Result updateByIds(@RequestBody List<Families> families){
        return Result.success(familiesService.updateBatchById(families));
    }

    /**
     * 通过学生id删除
     * @param fuid
     * @return
     */
    @DeleteMapping("/{fuid}")
    public Result del(@PathVariable Integer fuid){
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("fuid",fuid);
        return Result.success(familiesService.remove(queryWrapper));
    }
}

