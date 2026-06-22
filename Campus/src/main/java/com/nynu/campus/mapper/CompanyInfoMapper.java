package com.nynu.campus.mapper;

import com.nynu.campus.entity.CompanyInfo;
import org.apache.ibatis.annotations.*;
@Mapper
public interface CompanyInfoMapper {

    // 1. 注册时使用：只插入绑定的 userID 和 公司名称，其他留空以后再填
    @Insert("INSERT INTO company_info(user_id, company_name) VALUES(#{userId}, #{companyName})")
    int insertCompany(CompanyInfo companyInfo);

    // 你以后做“企业资料完善”页面时，直接调用这个方法就行了！
    @Update("UPDATE company_info SET industry=#{industry}, scale=#{scale}, address=#{address}, description=#{description}, contact_phone=#{contactPhone}, email=#{email} WHERE user_id=#{userId}")
    int updateCompanyInfo(CompanyInfo companyInfo);
    // 根据用户ID查询企业资料
    @Select("SELECT * FROM company_info WHERE user_id = #{userId}")
    CompanyInfo selectByUserId(Long userId);
}