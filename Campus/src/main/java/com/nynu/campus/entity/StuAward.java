package com.nynu.campus.entity;

public class StuAward {
    private Integer id;
    private Integer userId;       // 关联的学生ID
    private String awardDate;     // 获奖时间 (例如: "2023-10")
    private String awardName;     // 奖项名称 (例如: "国家励志奖学金")
    private String description;   // 详细描述

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public String getAwardDate() { return awardDate; }
    public void setAwardDate(String awardDate) { this.awardDate = awardDate; }
    public String getAwardName() { return awardName; }
    public void setAwardName(String awardName) { this.awardName = awardName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
