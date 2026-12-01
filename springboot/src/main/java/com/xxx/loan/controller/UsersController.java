package com.xxx.loan.controller;

import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xxx.loan.common.Constants;
import com.xxx.loan.common.Result;
import com.xxx.loan.controller.dto.UsersDTO;
import com.xxx.loan.controller.dto.UsersPageDTO;
import com.xxx.loan.entity.Users;
import com.xxx.loan.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.List;

@RestController
@RequestMapping("users")
public class UsersController {
    @Autowired
    UsersService usersService;

    //登录
    @PostMapping("/login")
    public Result login(@RequestBody UsersDTO usersDTO){
        String uAccount = usersDTO.getUaccount();
        String uPassword = usersDTO.getUpassword();
        if(StrUtil.isBlank(uAccount) || StrUtil.isBlank(uPassword)){
            return Result.error(Constants.CODE_400,"参数错误");
        }
        UsersDTO dto = usersService.login(usersDTO);
        return Result.success(dto);
    }

    //注册
    @PostMapping("/register")
    public Result register(@RequestBody UsersDTO usersDTO){
        String uAccount = usersDTO.getUaccount();
        String uPassword = usersDTO.getUpassword();
        if(StrUtil.isBlank(uAccount) || StrUtil.isBlank(uPassword)){
            return Result.error(Constants.CODE_400,"参数错误");
        }
        return Result.success(usersService.register(usersDTO));

    }

    //查询所有用户信息
    @GetMapping
    public Result findAll(){
        return Result.success(usersService.list());
    }

    /**
     * 通过用户名查询用户信息
     * @param uAccount
     * @return
     */
    @GetMapping("/uaccount/{uAccount}")
    public Result findByAccount(@PathVariable String uAccount){
        QueryWrapper<Users> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("uaccount",uAccount);
        return Result.success(usersService.getOne(queryWrapper));
    }

    /**
     * 通过id查询用户信息
     * @param uid
     * @return
     */
    @GetMapping("/{uid}")
    public Result findById(@PathVariable Integer uid){
        return Result.success(usersService.getById(uid));
    }

    /**
     * 添加用户
     * @param users
     * @return
     */
    @PostMapping
    public Result save(@RequestBody Users users){
        return Result.success(usersService.save(users));
    }

    /**
     * 根据id删除
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id){
        return Result.success(usersService.removeById(id));
    }

    /**
     * 更新
     * @param users
     * @return
     */
    @PutMapping
    public Result update(@RequestBody Users users){
        boolean b = usersService.updateById(users);
        return Result.success();
    }

    // mybatis-plus的分页查询
    @GetMapping("page")
    public Result findPage(@RequestParam Integer pageNum,
                                 @RequestParam Integer pageSize,
                                 @RequestParam(defaultValue = "") String uSchool,
                                 @RequestParam(defaultValue = "") String uDepartment,
                                 @RequestParam(defaultValue = "") String uMajor,
                                 @RequestParam(defaultValue = "") String uName){
        IPage<Users> page = new Page<>(pageNum,pageSize);
        QueryWrapper<Users> queryWrapper = new QueryWrapper<>();
        queryWrapper.like("uschool",uSchool);//设置根据姓名模糊查询，若还有其他条件 按照此例续写即可（默认通用and连接条件）
        queryWrapper.like("udepartment",uDepartment);
        queryWrapper.like("umajor",uMajor);
        queryWrapper.like("uname",uName);
        queryWrapper.orderByDesc("uid");
//        queryWrapper.or().like("u_sex",uSex);//需要用到or连接条件时照此例写
        return Result.success(usersService.page(page,queryWrapper));
    }

    /**
     * 批量删除
     * @param ids
     * @return
     */
    @DeleteMapping("/del/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids){
        return Result.success(usersService.removeByIds(ids));
    }

    /**
     * 导出接口
     */
    @GetMapping("/export")
    public void export(HttpServletResponse response) throws Exception{
        //从数据库中查询所有数据
        List<Users> list = usersService.list();
        //通过工具类创建writer写到磁盘路径
        //ExcelWriter writer = ExcelUtil.getWriter("d:/writeBeanTest.xlsx");
        //在内存操作，写出到浏览器
        ExcelWriter writer = ExcelUtil.getWriter(true);
        //自定义标题别名
        writer.addHeaderAlias("uid", "ID");
        writer.addHeaderAlias("uisapply", "合同签订情况");
        writer.addHeaderAlias("uschool", "学校");
        writer.addHeaderAlias("udepartment", "学院");
        writer.addHeaderAlias("umajor", "专业");
        writer.addHeaderAlias("ustuid", "学工号");
        writer.addHeaderAlias("avatar", "头像");
        writer.addHeaderAlias("sign", "个人签名");
        writer.addHeaderAlias("uname", "姓名");
        writer.addHeaderAlias("uaccount", "账号");
        writer.addHeaderAlias("upassword", "密码");
        writer.addHeaderAlias("uidentity", "身份");
        writer.addHeaderAlias("usex", "性别");
        writer.addHeaderAlias("utel", "联系电话");
        // 一次性写出内容，使用默认样式，强制输出标题
        writer.write(list, true);
        //设置浏览器响应的格式
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode("用户信息","UTF-8");
        response.setHeader("Content-Disposition","attachment;filename="+fileName+".xlsx");
        ServletOutputStream out=response.getOutputStream();
        writer.flush(out,true);
        out.close();
        writer.close();
    }

    /**
     * 导入接口
     */
    @PostMapping("/import")
    public Result imp(MultipartFile file) throws Exception{
        InputStream inputStream = file.getInputStream();
        ExcelReader reader = ExcelUtil.getReader(inputStream);
        //要求表头必须是英文，与Javabean的属性对应
        List<Users> list = reader.readAll(Users.class);
//        System.out.println(list);
//        List<Users> list1 = reader.read(0, 1, Users.class);
        return Result.success(usersService.saveBatch(list));
//        return Result.success();
    }

    /**
     * 通过指定uid数组实现的条件分页查询
     * @param usersPageDTO
     * @return
     */
    @PostMapping("/page/findByIds")
    public Result findByids(@RequestBody UsersPageDTO usersPageDTO){
        IPage<Users> page = new Page<>(usersPageDTO.getPagenum(),usersPageDTO.getPagesize());
        QueryWrapper<Users> queryWrapper = new QueryWrapper<>();
        System.out.println(usersPageDTO.getIds());
        queryWrapper.in("uid",usersPageDTO.getIds());
        if(usersPageDTO.getSearchschool() == null)
            usersPageDTO.setSearchschool("");
        if(usersPageDTO.getSearchdepartment() == null)
            usersPageDTO.setSearchdepartment("");
        if(usersPageDTO.getSearchmajor() == null)
            usersPageDTO.setSearchmajor("");
        if(usersPageDTO.getSearchname() == null)
            usersPageDTO.setSearchname("");
        queryWrapper.like("uschool",usersPageDTO.getSearchschool());
        queryWrapper.like("udepartment",usersPageDTO.getSearchdepartment());
        queryWrapper.like("umajor",usersPageDTO.getSearchmajor());
        queryWrapper.like("uname",usersPageDTO.getSearchname());
        queryWrapper.orderByDesc("uid");
        IPage<Users> usersIPage = usersService.page(page, queryWrapper);
        return Result.success(usersIPage);
    }

    /**
     * 修改密码
     * @param usersDTO
     * @return
     */
    @PutMapping("/updatepwd")
    public Result updatePwd(@RequestBody UsersDTO usersDTO){
        return Result.success(usersService.updatePwd(usersDTO.getUpassword(),usersDTO.getUid()));
    }
}
