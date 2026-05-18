package com.jobplus.repository;

import com.jobplus.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 职位申请数据访问层
 */
@Repository
public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

    /**
     * 根据用户ID查询申请记录
     */
    List<JobApplication> findByUserId(Long userId);

    /**
     * 根据职位ID查询申请记录
     */
    List<JobApplication> findByJobId(Long jobId);

    /**
     * 根据简历ID查询申请记录
     */
    List<JobApplication> findByResumeId(Long resumeId);

    /**
     * 根据状态查询
     */
    List<JobApplication> findByStatus(JobApplication.ApplicationStatus status);

    /**
     * 检查用户是否已申请某职位
     */
    boolean existsByUserIdAndJobId(Long userId, Long jobId);
}
