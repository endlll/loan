package com.xxx.loan.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xxx.loan.common.Result;
import com.xxx.loan.entity.Contract;
import com.xxx.loan.service.IContractService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author baomidou
 * @since 2023-05-12
 */
@RestController
@RequestMapping("/contract")
public class ContractController {
    @Autowired
    private IContractService contractService;

    /**
     * 通过学生id查询
     * @param uid
     * @return
     */
    @GetMapping("/{uid}")
    public Result getByUid(@PathVariable Integer uid){
        QueryWrapper<Contract> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("stuid",uid);
        return Result.success(contractService.getOne(queryWrapper));
    }

    /**
     * 查询所有
     * @return
     */
    @GetMapping
    public Result getAll(){
        return Result.success(contractService.list());
    }

    /**
     * 新增和更新接口
     * @param contract
     * @return
     */
    @PostMapping
    public Result saveOrUpdate(@RequestBody Contract contract){
        System.out.println(contract);
        return Result.success(contractService.saveOrUpdate(contract));
    }

    /**
     * 通过学生id删除
     * @param stuid
     * @return
     */
    @DeleteMapping("/{stuid}")
    public Result del(@PathVariable Integer stuid){
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("stuid",stuid);
        return Result.success(contractService.remove(queryWrapper));
    }
}

