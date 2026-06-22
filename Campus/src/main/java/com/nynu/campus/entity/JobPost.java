package com.nynu.campus.entity;

import java.util.Date;
/**
 * @Author crowed by @康
 * @Date 2026/3/1 上午11:23
 */
public class JobPost {
    private Long id;
    private Long companyId;
    private String jobTitle;
    private String jobType;
    private String salaryRange;
    private String location;
    private String requirement;
    private Integer status;
    private Date createTime;
    // 用于接收联表查询出来的企业名称
    private String companyName;

    // 请使用 IDE 自动生成 Getter 和 Setter 方法，此处省略以节省空间
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    public String getJobType() { return jobType; }
    public void setJobType(String jobType) { this.jobType = jobType; }
    public String getSalaryRange() { return salaryRange; }
    public void setSalaryRange(String salaryRange) { this.salaryRange = salaryRange; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public Long getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public String getRequirement() {
        return requirement;
    }

    public void setRequirement(String requirement) {
        this.requirement = requirement;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
}
