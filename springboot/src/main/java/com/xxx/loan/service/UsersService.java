package com.xxx.loan.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xxx.loan.controller.dto.UsersDTO;
import com.xxx.loan.entity.Users;

import java.util.List;

public interface UsersService extends IService<Users> {
    UsersDTO login(UsersDTO usersDTO);

    UsersDTO register(UsersDTO usersDTO);

    int updatePwd(String pwd,int uid);
//    public List<Users> findAll();
//    public Integer save(Users users);
//    public Integer update(Users users);
//    public Integer delete(Integer u_id);
//    //分页查询
//    public List<Users> selectPage(Integer pageNum, Integer pageSize);
//    public Integer selectTotal();
}
