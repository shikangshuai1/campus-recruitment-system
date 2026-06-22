package com.nynu.campus.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional; // 导入事务管理，保证两张表同时成功或失败
import com.alibaba.fastjson.JSONObject;
import com.nynu.campus.entity.SysUser;
import com.nynu.campus.mapper.SysUserMapper;

// 导入企业信息相关的类（请确保你已经创建了这两个文件）
import com.nynu.campus.entity.CompanyInfo;
import com.nynu.campus.mapper.CompanyInfoMapper;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
public class UserController {
    
    @Autowired
    private SysUserMapper sysUserMapper;

    // 注入企业信息的 Mapper
    @Autowired
    private CompanyInfoMapper companyInfoMapper;

    // ================= 登录接口  =================
    @PostMapping("/login")
    public String login(@RequestBody SysUser user) {
        JSONObject result = new JSONObject();
        SysUser loginUser = sysUserMapper.login(user.getUsername(), user.getPassword());
        
        if (loginUser != null) {
            if (loginUser.getStatus() != null && loginUser.getStatus() == 0) {
                result.put("code", 403); 
                result.put("message", "您的账号已被管理员封禁，请联系客服！");
                return result.toJSONString(); 
            }
            loginUser.setPassword(null); 
            result.put("code", 200);
            result.put("message", "登录成功");
            result.put("data", loginUser);
        } else {
            result.put("code", 400);
            result.put("message", "用户名或密码错误");
        }
        return result.toJSONString();
    }

    // ================= 注册接口 =================
    @PostMapping("/register")
    @Transactional //  极其重要：加上事务注解，一旦下面存企业表报错，上面的用户表也会自动撤销！
    public String register(@RequestBody JSONObject registerData) { // 修改：改为接收 JSONObject，方便提取前端传来的额外字段
        JSONObject result = new JSONObject();
        
        // 解析前端传过来的所有数据
        String username = registerData.getString("username");
        String password = registerData.getString("password");
        Integer roleType = registerData.getInteger("roleType");
        String companyName = registerData.getString("companyName");

        // 1. 检查用户名是否存在
        if (sysUserMapper.checkUsernameExist(username) > 0) {
            result.put("code", 400);
            result.put("message", "用户名已存在");
            return result.toJSONString();
        }
        
        // 2. 组装 SysUser 对象并插入用户表
        SysUser user = new SysUser();
        user.setUsername(username);
        user.setPassword(password);
        user.setRoleType(roleType);
        
        int rows = sysUserMapper.register(user);
        
        if (rows > 0) {
            //  3. 如果是企业注册 (roleType == 2)，立刻在 company_info 表建档！
            if (roleType != null && roleType == 2) {
                CompanyInfo company = new CompanyInfo();
                company.setUserId(user.getId()); // 注意：需要 sysUserMapper 的 insert 语句配置了返回主键 ID！
                company.setCompanyName(companyName);
                
                companyInfoMapper.insertCompany(company); // 存入企业表
            }

            result.put("code", 200);
            result.put("message", "注册成功");
        } else {
            result.put("code", 500);
            result.put("message", "注册失败，请稍后再试");
        }
        return result.toJSONString();
    }

    // ================= 管理员接口  =================
    @GetMapping("/list")
    public String getAllUsers() {
        JSONObject result = new JSONObject();
        List<SysUser> users = sysUserMapper.selectAllUsers();
        result.put("code", 200);
        result.put("message", "获取用户列表成功");
        result.put("data", users);
        return result.toJSONString();
    }

    @PutMapping("/status")
    public JSONObject updateStatus(@RequestBody SysUser user) {
        JSONObject result = new JSONObject();
        try {
            sysUserMapper.updateStatus(user.getId(), user.getStatus());
            result.put("code", 200);
            result.put("message", "状态更新成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "状态更新失败");
        }
        return result;
    }

    // 获取当前登录企业的资料
    @GetMapping("/companyInfo/{userId}")
    public JSONObject getCompanyInfo(@PathVariable Long userId) {
        JSONObject result = new JSONObject();
        CompanyInfo company = companyInfoMapper.selectByUserId(userId);
        
        if (company != null) {
            result.put("code", 200);
            result.put("data", company);
        } else {
            result.put("code", 404);
            result.put("message", "未找到该企业信息");
        }
        return result;
    }

    //  保存/更新企业完整资料 接口
    @PostMapping("/companyInfo/save")
    public JSONObject saveCompanyInfo(@RequestBody CompanyInfo companyInfo) {
        JSONObject result = new JSONObject();
        try {
            // 1. 先尝试正常更新
            int rows = companyInfoMapper.updateCompanyInfo(companyInfo);
            
            // 👇 核心魔法：如果 rows == 0，说明它是没建档的“老账号”！
            if (rows == 0) {
                // 没坑位是吧？我先用你的 ID 和名字强行建个档！
                companyInfoMapper.insertCompany(companyInfo);
                // 建完档之后，再把你刚填的电话、简介什么的完整更新进去！
                rows = companyInfoMapper.updateCompanyInfo(companyInfo);
            }

            if (rows > 0) {
                result.put("code", 200);
                result.put("message", "企业资料保存成功");
            } else {
                result.put("code", 500);
                result.put("message", "保存失败，系统异常");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "保存出现异常：" + e.getMessage());
        }
        return result;
    }
    // ================= 账号安全：修改密码接口 =================
    @PutMapping("/password")
    public JSONObject updatePassword(@RequestBody JSONObject params) {
        JSONObject result = new JSONObject();
        
        // 1. 解析前端传来的参数
        Long userId = params.getLong("userId");
        String oldPassword = params.getString("oldPassword");
        String newPassword = params.getString("newPassword");

        // 2. 核心风控：根据 ID 查出数据库里的真实用户信息
        SysUser user = sysUserMapper.selectById(userId);
        
        // 3. 校验旧密码是否正确（防止别人盗号后直接改密码）
        if (user == null || !user.getPassword().equals(oldPassword)) {
            result.put("code", 400);
            result.put("message", "原密码输入错误，请重试！");
            return result;
        }

        // 4. 校验通过，执行底层 UPDATE 修改密码
        int rows = sysUserMapper.updatePassword(userId, newPassword);
        
        if (rows > 0) {
            result.put("code", 200);
            result.put("message", "密码修改成功，请重新登录！");
        } else {
            result.put("code", 500);
            result.put("message", "系统繁忙，密码修改失败");
        }
        return result;
    }
}