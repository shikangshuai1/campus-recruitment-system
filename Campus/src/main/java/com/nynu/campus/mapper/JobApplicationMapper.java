package com.nynu.campus.mapper;


import com.nynu.campus.entity.JobApplication;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface JobApplicationMapper {
    // 1. 学生投递简历
    @Insert("INSERT INTO job_application(student_id, job_id, company_id, status, apply_time) " +
            "VALUES(#{studentId}, #{jobId}, #{companyId}, 0, NOW())")
    int applyJob(JobApplication application);

    // 2. 防重查：检查学生是不是已经投过这个岗位了
    @Select("SELECT COUNT(*) FROM job_application WHERE student_id = #{studentId} AND job_id = #{jobId}")
    int checkAlreadyApplied(@Param("studentId") Long studentId, @Param("jobId") Long jobId);

    // 3. HR 查看自己公司的收件箱（联表查询岗位名称和学生姓名）
    @Select("SELECT a.*, j.job_title as jobTitle, IFNULL(p.real_name, '未完善姓名(新用户)') as studentName " +
            "FROM job_application a " +
            "LEFT JOIN job_post j ON a.job_id = j.id " +
            "LEFT JOIN stu_profile p ON a.student_id = p.user_id " +
            "WHERE a.company_id = #{companyId} ORDER BY a.apply_time DESC")
    List<JobApplication> getApplicationsByCompanyId(Long companyId);

    // 4. HR 修改简历状态（邀请面试/拒绝）
    @Update("UPDATE job_application SET status = #{status} WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
    //学生查看自己的投递记录（联表查询岗位名称）
    @Select("SELECT a.*, j.job_title as jobTitle " +
            "FROM job_application a " +
            "LEFT JOIN job_post j ON a.job_id = j.id " +
            "WHERE a.student_id = #{studentId} ORDER BY a.apply_time DESC")
    List<JobApplication> getApplicationsByStudentId(Long studentId);
}
