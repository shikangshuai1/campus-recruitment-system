package com.nynu.campus.mapper;

import org.apache.ibatis.annotations.*;
import java.util.List;
import com.nynu.campus.entity.StuAward;

@Mapper
public interface StuAwardMapper {
    // 1. 根据学生ID查询他的所有获奖记录（按时间倒序）
    @Select("SELECT * FROM stu_award WHERE user_id = #{userId} ORDER BY award_date DESC")
    List<StuAward> selectByUserId(Integer userId);

    // 2. 新增一条获奖记录
    @Insert("INSERT INTO stu_award(user_id, award_date, award_name, description) VALUES(#{userId}, #{awardDate}, #{awardName}, #{description})")
    int insert(StuAward award);

    // 3. 删除某条记录
    @Delete("DELETE FROM stu_award WHERE id = #{id}")
    int deleteById(Integer id);
}
