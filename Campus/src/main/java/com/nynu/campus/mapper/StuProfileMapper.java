package com.nynu.campus.mapper;

import com.nynu.campus.entity.StuProfile;
import org.apache.ibatis.annotations.*;

@Mapper
public interface StuProfileMapper {

    // 
    @Select("SELECT * FROM stu_profile WHERE user_id = #{userId}")
    StuProfile getByUserId(Long userId);

    // 第一次填写时，插入新数据
    @Insert("INSERT INTO stu_profile(user_id, real_name, gender, phone, email) " +
            "VALUES(#{userId}, #{realName}, #{gender}, #{phone}, #{email})")
    int insertProfile(StuProfile profile);

    // 修改资料时，更新原有数据
    @Update("UPDATE stu_profile SET real_name = #{realName}, gender = #{gender}, " +
            "phone = #{phone}, email = #{email} WHERE user_id = #{userId}")
    int updateProfile(StuProfile profile);
}