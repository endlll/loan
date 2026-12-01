package com.xxx.loan.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xxx.loan.entity.Users;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UsersMapper extends BaseMapper<Users> {
//    @Select("select * from users")
//    List<Users> findAll();
//
//    @Insert("insert into users (u_name,u_account,u_password,u_identity,u_sex,u_tel) values (#{u_name},#{u_account},#{u_password},#{u_identity},#{u_sex},#{u_tel})")
//    int save(Users users);
//
    int update(Users users);
    int updatePwd(String pwd,int uid);
//
//    @Delete("delete from users where u_id = #{u_id}")
//    int delete(int u_id);
//
//    @Select("select * from users limit #{pageNum},#{pageSize}")
//    List<Users> selectPage(Integer pageNum, Integer pageSize);
//
//    @Select("select count(*) from users")
//    Integer selectTotal();
}
