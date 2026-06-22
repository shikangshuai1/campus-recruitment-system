package com.nynu.campus.controller;

import com.alibaba.fastjson.JSONObject;
import com.nynu.campus.entity.StuEducation;
import com.nynu.campus.entity.StuProject;
import com.nynu.campus.mapper.StuEducationMapper;
import com.nynu.campus.mapper.StuProjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/resume")
@CrossOrigin(origins = "*")
public class ResumeController {

    @Autowired
    private StuEducationMapper eduMapper;
    
    @Autowired
    private StuProjectMapper projectMapper;

    // ================== 教育经历接口 ==================
    @GetMapping("/edu/{userId}")
    public String getEduList(@PathVariable Long userId) {
        JSONObject result = new JSONObject();
        List<StuEducation> list = eduMapper.selectByUserId(userId);
        result.put("code", 200);
        result.put("data", list);
        return result.toJSONString();
    }

    @PostMapping("/edu/add")
    public String addEdu(@RequestBody StuEducation edu) {
        eduMapper.insertEdu(edu);
        JSONObject result = new JSONObject();
        result.put("code", 200);
        result.put("message", "教育经历添加成功！");
        return result.toJSONString();
    }

    @DeleteMapping("/edu/del/{id}")
    public String delEdu(@PathVariable Long id) {
        eduMapper.deleteById(id);
        JSONObject result = new JSONObject();
        result.put("code", 200);
        result.put("message", "删除成功");
        return result.toJSONString();
    }

    // ================== 项目经验接口 ==================
    @GetMapping("/project/{userId}")
    public String getProjectList(@PathVariable Long userId) {
        JSONObject result = new JSONObject();
        List<StuProject> list = projectMapper.selectByUserId(userId);
        result.put("code", 200);
        result.put("data", list);
        return result.toJSONString();
    }

    @PostMapping("/project/add")
    public String addProject(@RequestBody StuProject project) {
        projectMapper.insertProject(project);
        JSONObject result = new JSONObject();
        result.put("code", 200);
        result.put("message", "项目经验添加成功！");
        return result.toJSONString();
    }

    @DeleteMapping("/project/del/{id}")
    public String delProject(@PathVariable Long id) {
        projectMapper.deleteById(id);
        JSONObject result = new JSONObject();
        result.put("code", 200);
        result.put("message", "删除成功");
        return result.toJSONString();
    }
}