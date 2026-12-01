package com.xxx.loan.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xxx.loan.common.Result;
import com.xxx.loan.entity.Attachment;
import com.xxx.loan.service.IAttachmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author baomidou
 * @since 2023-04-19
 */
@RestController
@RequestMapping("/attachment")
public class AttachmentController {
    @Autowired
    private IAttachmentService attachmentService;

    /**
     * 查询所有数据
     * @return
     */
    @GetMapping
    public Result getAll(){
        return Result.success(attachmentService.list());
    }

    /**
     * 分页查询接口
     * @param pageNum
     * @param pageSize
     * @return
     */
    @GetMapping("page")
    public Result findPage(@RequestParam Integer pageNum,
                           @RequestParam Integer pageSize) {
        Page<Attachment> page = new Page<>();
        QueryWrapper<Attachment> queryWrapper = new QueryWrapper<>();
        return Result.success(attachmentService.page(page, queryWrapper));
    }

    /**
     * 新增和更新接口
     * @param attachment
     * @return
     */
    @PostMapping
    public Result saveOrUpdate(@RequestBody Attachment attachment){
        return Result.success(attachmentService.saveOrUpdate(attachment));
    }

    /**
     * 通过id删除
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Result del(@PathVariable Integer id){
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("aid",id);
        return Result.success(attachmentService.remove(queryWrapper));
    }

    /**
     * 通过id数组批量删除
     * @param ids
     * @return
     */
    @DeleteMapping("/del/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids){
        return Result.success(attachmentService.removeByIds(ids));
    }
}

