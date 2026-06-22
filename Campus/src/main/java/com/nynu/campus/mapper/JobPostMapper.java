package com.nynu.campus.mapper;

import com.nynu.campus.entity.JobPost;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Delete;
import java.util.List;

/**
 * @Author crowed by @康
 * @Date 2026/3/1 上午11:25
 */
    @Mapper
    public interface JobPostMapper {
        // 查询所有处于招聘中(status=1)的职位
       // 联表查询：通过 job_post 的 company_id 关联 company_info 的 user_id
    @Select("SELECT j.*, c.company_name AS companyName " +
       "FROM job_post j " +
       "LEFT JOIN company_info c ON j.company_id = c.user_id " +
       "WHERE j.status = 1 " +
       // 如果没传参数就全查，如果传了就模糊匹配！
       "AND (#{companyName} IS NULL OR #{companyName} = '' OR c.company_name LIKE CONCAT('%', #{companyName}, '%')) " +
       "ORDER BY j.create_time DESC")
      List<JobPost> selectActiveJobs(@Param("companyName") String companyName);
    @Insert("INSERT INTO job_post(company_id, job_title, job_type, salary_range, location, requirement, status, create_time) " +
            "VALUES(#{companyId}, #{jobTitle}, #{jobType}, #{salaryRange}, #{location}, #{requirement}, 1, NOW())")
    int insertJob(JobPost job); 
    //      根据 ID 删除职位
    @Delete("DELETE FROM job_post WHERE id = #{id}")
    int deleteById(Integer id);

    // 👇 终极版全能搜索：同时匹配企业名、职位名、地点！
    @Select("SELECT j.*, c.company_name AS companyName " +
            "FROM job_post j " +
            "LEFT JOIN company_info c ON j.company_id = c.user_id " +
            "WHERE (#{keyword} IS NULL OR #{keyword} = '' " +
            "OR c.company_name LIKE CONCAT('%', #{keyword}, '%') " +
            "OR j.job_title LIKE CONCAT('%', #{keyword}, '%') " +
            "OR j.location LIKE CONCAT('%', #{keyword}, '%')) " +
            "ORDER BY j.create_time DESC")
    List<JobPost> selectAllJobs(@Param("keyword") String keyword);



    }
