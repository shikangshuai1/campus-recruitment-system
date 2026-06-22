package com.nynu.campus.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.alibaba.fastjson.JSONObject;
import com.nynu.campus.entity.StuProfile;
import com.nynu.campus.mapper.StuProfileMapper;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "*")
public class StuProfileController {
    
    @Autowired
    private StuProfileMapper stuProfileMapper;

    // 获取个人信息接口
    @GetMapping("/{userId}")
    public String getProfile(@PathVariable Long userId) {
        JSONObject result = new JSONObject();
        StuProfile profile = stuProfileMapper.getByUserId(userId);
        
        result.put("code", 200);
        result.put("message", "查询成功");
        result.put("data", profile); // 如果数据库里还没填过，这里返回的 data 就是 null
        return result.toJSONString();
    }

    // 保存或更新个人信息接口
    @PostMapping("/save")
    public String saveProfile(@RequestBody StuProfile profile) {
        JSONObject result = new JSONObject();
        
        // 1. 先查一下数据库里有没有这个人的资料
        StuProfile existProfile = stuProfileMapper.getByUserId(profile.getUserId());
        int rows = 0;
        
        if (existProfile == null) {
            // 2. 如果没有，说明是第一次填，执行 INSERT
            rows = stuProfileMapper.insertProfile(profile);
        } else {
            // 3. 如果已经有了，执行 UPDATE 修改
            rows = stuProfileMapper.updateProfile(profile);
        }
        
        if (rows > 0) {
            result.put("code", 200);
            result.put("message", "个人信息保存成功！");
        } else {
            result.put("code", 500);
            result.put("message", "保存失败，请重试");
        }
        return result.toJSONString();
    }
}
