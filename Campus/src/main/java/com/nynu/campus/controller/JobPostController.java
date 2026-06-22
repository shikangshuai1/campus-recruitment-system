package com.nynu.campus.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.alibaba.fastjson.JSONObject;
import com.nynu.campus.entity.JobPost;
import com.nynu.campus.mapper.JobPostMapper;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "*") // 允许前端 Vue 跨域请求
public class JobPostController {

    @Autowired
    private JobPostMapper jobPostMapper;

   
    // 修改获取职位列表的接口，加上 @RequestParam
    @GetMapping("/list/active") // 你的接口路径可能不一样，保持你原来的路径即可
    public JSONObject getActiveJobs(@RequestParam(required = false) String companyName) {
        JSONObject result = new JSONObject();
        // 把前端传过来的 companyName 塞进 Mapper 里
        List<JobPost> jobs = jobPostMapper.selectActiveJobs(companyName);
        
        result.put("code", 200);
        result.put("message", "获取成功");
        result.put("data", jobs);
        return result;
    }
   // 管理员专属接口，加上参数接收
   @GetMapping("/list")
   public JSONObject getAllJobs(@RequestParam(required = false) String keyword) {
       JSONObject result = new JSONObject();
       
       // 👇 把前端传过来的 companyName 传给 Mapper
       List<JobPost> jobs = jobPostMapper.selectAllJobs(keyword);
       
       result.put("code", 200);
       result.put("message", "获取成功");
       result.put("data", jobs); 
       return result;
   }
    // 发布职位的接口
    @PostMapping("/add")
    public String addJob(@RequestBody JobPost job) {
        JSONObject result = new JSONObject();
        
        // 执行插入数据库的操作
        int rows = jobPostMapper.insertJob(job);
        
        if (rows > 0) {
            result.put("code", 200);
            result.put("message", "职位发布成功！");
        } else {
            result.put("code", 500);
            result.put("message", "发布失败，请稍后重试");
        }
        return result.toJSONString();
    }

    // 处理前端发来的下架(删除)请求//
    @DeleteMapping("/del/{id}")
    public String deleteJob(@PathVariable Integer id) {
        JSONObject result = new JSONObject();
        try {
            // 调用 mapper 执行删除
            jobPostMapper.deleteById(id); 
            
            result.put("code", 200);
            result.put("message", "职位下架成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "系统繁忙，下架失败");
        }
        return result.toJSONString(); // 如果你原来返回的是对象，就保持你原来的 return 格式
    }   
    
}