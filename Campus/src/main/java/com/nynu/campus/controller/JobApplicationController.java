package com.nynu.campus.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.alibaba.fastjson.JSONObject;
import com.nynu.campus.entity.JobApplication;
import com.nynu.campus.mapper.JobApplicationMapper;
import java.util.List;

@RestController
@RequestMapping("/api/application")
@CrossOrigin(origins = "*")
public class JobApplicationController {

    @Autowired
    private JobApplicationMapper applicationMapper;

    // 学生投递接口
    @PostMapping("/apply")
    public String apply(@RequestBody JobApplication app) {
        JSONObject result = new JSONObject();
        // 先检查是否重复投递
        if (applicationMapper.checkAlreadyApplied(app.getStudentId(), app.getJobId()) > 0) {
            result.put("code", 400);
            result.put("message", "您已经投递过该职位，请勿重复投递！");
            return result.toJSONString();
        }
        
        applicationMapper.applyJob(app);
        result.put("code", 200);
        result.put("message", "投递成功！企业HR将尽快查阅您的简历。");
        return result.toJSONString();
    }

    // HR 获取收件箱列表接口
    @GetMapping("/company/{companyId}")
    public String getCompanyApps(@PathVariable Long companyId) {
        JSONObject result = new JSONObject();
        List<JobApplication> apps = applicationMapper.getApplicationsByCompanyId(companyId);
        result.put("code", 200);
        result.put("data", apps);
        return result.toJSONString();
    }

    // HR 更新简历状态接口
    @PostMapping("/status")
    public String updateStatus(@RequestBody JobApplication app) {
        applicationMapper.updateStatus(app.getId(), app.getStatus());
        JSONObject result = new JSONObject();
        result.put("code", 200);
        result.put("message", "简历状态已更新");
        return result.toJSONString();
    }
    //学生获取自己投递记录的接口
    @GetMapping("/student/{studentId}")
    public String getStudentApps(@PathVariable Long studentId) {
        JSONObject result = new JSONObject();
        List<JobApplication> apps = applicationMapper.getApplicationsByStudentId(studentId);
        
        result.put("code", 200);
        result.put("message", "查询成功");
        result.put("data", apps);
        
        return result.toJSONString();
    }
}    
