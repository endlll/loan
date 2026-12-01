package com.xxx.loan.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxx.loan.common.Constants;
import com.xxx.loan.controller.dto.UsersDTO;
import com.xxx.loan.entity.Users;
import com.xxx.loan.exception.ServiceException;
import com.xxx.loan.mapper.UsersMapper;
import com.xxx.loan.service.UsersService;
import com.xxx.loan.utils.TokenUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsersServiceImpl extends ServiceImpl<UsersMapper,Users> implements UsersService {
    @Autowired
    UsersMapper usersMapper;

    @Override
    public UsersDTO login(UsersDTO usersDTO) {
        Users one = getUserInfo(usersDTO);
        if(one != null){
            BeanUtil.copyProperties(one,usersDTO,true);//one中包含usersDTO的属性，将one的对应属性值赋值给usersDTO
            //设置token
            String token = TokenUtils.genToken(one.getUid().toString(),one.getUpassword());
            usersDTO.setToken(token);
            return usersDTO;
        }else {
            throw new ServiceException(Constants.CODE_600,"用户名或密码错误！");
        }
    }

    @Override
    public UsersDTO register(UsersDTO usersDTO) {
        QueryWrapper<Users> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("uaccount",usersDTO.getUaccount());
        Users one;
        try {
            one = getOne(queryWrapper);
        }catch (Exception e){
            throw new ServiceException(Constants.CODE_500,"系统错误！");
        }
        if(one == null){
            one = new Users();
            BeanUtil.copyProperties(usersDTO,one,true);
            save(one);
        }else {
            throw new ServiceException(Constants.CODE_600,"用户已存在！");
        }

        return null;
    }

    @Override
    public int updatePwd(String pwd, int uid) {
        return usersMapper.updatePwd(pwd,uid);
    }

    private Users getUserInfo(UsersDTO usersDTO){
        QueryWrapper<Users> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("uaccount",usersDTO.getUaccount());
        queryWrapper.eq("upassword",usersDTO.getUpassword());
        Users one;
        try {
            one = getOne(queryWrapper);
        }catch (Exception e){
            throw new ServiceException(Constants.CODE_500,"系统错误！");
        }
        return one;
    }



//
//    @Override
//    public List<Users> findAll() {
//        List<Users> all = usersMapper.findAll();
//        return all;
//    }
//
//    @Override
//    public Integer save(Users users) {
//        return usersMapper.save(users);
//    }
//
//    @Override
//    public Integer update(Users users) {
//        return usersMapper.update(users);
//    }
//
//    @Override
//    public Integer delete(Integer u_id) {
//        return usersMapper.delete(u_id);
//    }
//
//    @Override
//    public List<Users> selectPage(Integer pageNum, Integer pageSize) {
//        return usersMapper.selectPage(pageNum, pageSize);
//    }
//
//    @Override
//    public Integer selectTotal() {
//        return usersMapper.selectTotal();
//    }
}
