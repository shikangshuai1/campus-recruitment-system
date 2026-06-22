package com.nynu.campus.mapper;

import org.apache.ibatis.annotations.*;
import java.util.List;
import com.nynu.campus.entity.StuProject;

@Mapper
public interface StuProjectMapper {
    @Select("SELECT * FROM stu_project WHERE user_id = #{userId} ORDER BY id DESC")
    List<StuProject> selectByUserId(Long userId);

    @Insert("INSERT INTO stu_project(user_id, project_name, project_role, description) " +
        "VALUES(#{userId}, #{projectName}, #{role}, #{description})")
    int insertProject(StuProject project);

    @Delete("DELETE FROM stu_project WHERE id = #{id}")
    int deleteById(Long id);
}
