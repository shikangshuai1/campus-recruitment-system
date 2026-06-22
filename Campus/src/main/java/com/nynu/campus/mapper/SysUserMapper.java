package com.nynu.campus.mapper;

import org.apache.ibatis.annotations.*;
import com.nynu.campus.entity.SysUser;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface SysUserMapper {
    // 登录查询
    @Select("SELECT * FROM sys_user WHERE username = #{username} AND password = #{password}")
    SysUser login(@Param("username") String username, @Param("password") String password);

    // 检查用户名是否已存在
    @Select("SELECT COUNT(*) FROM sys_user WHERE username = #{username}")
    int checkUsernameExist(String username);

    // 注册新用户
    @Insert("INSERT INTO sys_user(username, password, role_type) VALUES(#{username}, #{password}, #{roleType})")
    @Options(useGeneratedKeys = true, keyProperty = "id") // 👈 新增：向数据库索要刚生成的 ID
    int register(SysUser user);

    //管理员查看所有用户列表（不查询密码）
    @Select("SELECT id, username, role_type as roleType, status, create_time as createTime " +
            "FROM sys_user ORDER BY create_time DESC")
    List<SysUser> selectAllUsers();
    //管理员修改用户状态
    @Update("UPDATE sys_user SET status = #{status} WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
    // 1. 根据 ID 查询用户信息（用于校验旧密码）
    @Select("SELECT * FROM sys_user WHERE id = #{id}")
    SysUser selectById(Long id);

    // 2. 根据 ID 修改密码
    @Update("UPDATE sys_user SET password = #{newPassword} WHERE id = #{id}")
    int updatePassword(@Param("id") Long id, @Param("newPassword") String newPassword);
}
