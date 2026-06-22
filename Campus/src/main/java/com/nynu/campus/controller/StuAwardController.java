package com.nynu.campus.controller; // 注意换成你自己的包名

import com.alibaba.fastjson.JSONObject;
import com.nynu.campus.entity.StuAward;
import com.nynu.campus.mapper.StuAwardMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/award")
@CrossOrigin // 防御 CORS 跨域问题
public class StuAwardController {

    @Autowired
    private StuAwardMapper stuAwardMapper;

    // 1. 获取学生的获奖列表
    @GetMapping("/list/{userId}")
    public String getAwardList(@PathVariable Integer userId) {
        JSONObject result = new JSONObject();
        List<StuAward> list = stuAwardMapper.selectByUserId(userId);
        result.put("code", 200);
        result.put("data", list);
        result.put("message", "查询成功");
        return result.toJSONString();
    }

    // 2. 学生添加获奖经历
    @PostMapping("/save")
    public String saveAward(@RequestBody StuAward award) {
        JSONObject result = new JSONObject();
        try {
            stuAwardMapper.insert(award);
            result.put("code", 200);
            result.put("message", "添加获奖经历成功！");
        } catch (Exception e) {
            e.printStackTrace(); 
            
            result.put("code", 500);
            result.put("message", "添加失败，请检查数据");
        }
        return result.toJSONString();
    }

    // 3. 删除获奖经历
    @DeleteMapping("/del/{id}")
    public String deleteAward(@PathVariable Integer id) {
        JSONObject result = new JSONObject();
        try {
            stuAwardMapper.deleteById(id);
            result.put("code", 200);
            result.put("message", "删除成功！");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "删除失败");
        }
        return result.toJSONString();
    }
}