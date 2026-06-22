package com.nynu.campus.mapper;

import com.nynu.campus.entity.StuEducation;
import org.apache.ibatis.annotations.*;
import java.util.List;
@Mapper
public interface StuEducationMapper {
    // 查询某个学生的全部教育经历
    @Select("SELECT id, user_id, school_name, degree, major, " +
    "start_date AS startTime, end_date AS endTime " + // 重点：把数据库的列名 起个别名叫 startTime
    "FROM stu_education WHERE user_id = #{userId}")
        List<StuEducation> selectByUserId(Long userId);
    // 新增教育经历
    @Insert("INSERT INTO stu_education(user_id, school_name, degree, major, start_date, end_date) " +
        "VALUES(#{userId}, #{schoolName}, #{degree}, #{major}, #{startTime}, #{endTime})")
    int insertEdu(StuEducation edu);    

    // 删除某条经历
    @Delete("DELETE FROM stu_education WHERE id = #{id}")
    int deleteById(Long id);
    
}
