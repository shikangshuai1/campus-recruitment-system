package com.nynu.campus.entity;

import java.util.Date;

public class JobApplication {
    private Long id;
    private Long studentId;
    private Long jobId;
    private Long companyId;
    private Integer status; // 0-待查看, 1-已查看, 2-邀请面试, 3-已拒绝
    private Date applyTime;

    // 下面这两个字段数据库表里没有，是为了给前端HR展示用的（联合查询出来的结果）
    private String jobTitle;    // 投递的职位名称
    private String studentName; // 投递人的真实姓名

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public Long getJobId() { return jobId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }
    public Long getCompanyId() { return companyId; }
    public void setCompanyId(Long companyId) { this.companyId = companyId; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public Date getApplyTime() { return applyTime; }
    public void setApplyTime(Date applyTime) { this.applyTime = applyTime; }
    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
}
