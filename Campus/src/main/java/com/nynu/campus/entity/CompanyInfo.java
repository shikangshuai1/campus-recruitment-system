package com.nynu.campus.entity;

/**
 * 企业信息实体类
 * 对应数据库中的 company_info 表
 */
public class CompanyInfo {
    
    private Long id;            // 主键
    private Long userId;        // 关联的用户ID
    private String companyName; // 企业名称
    private String industry;    // 所属行业
    private String scale;       // 企业规模
    private String address;     // 企业地址
    private String description; // 企业简介
    private String contactPhone;// 联系电话
    private String email; // 官方招聘邮箱
    // ================= Get 和 Set 方法 =================
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getIndustry() { return industry; }
    public void setIndustry(String industry) { this.industry = industry; }

    public String getScale() { return scale; }
    public void setScale(String scale) { this.scale = scale; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}