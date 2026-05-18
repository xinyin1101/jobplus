package com.jobplus.service;

import com.jobplus.dto.JobApplicationDto;
import com.jobplus.entity.JobApplication;

import java.util.List;

/**
 * 职位申请服务接口
 */
public interface JobApplicationService {

    /**
     * 申请职位
     */
    JobApplication apply(JobApplicationDto applicationDto, Long userId);

    /**
     * 更新申请状态
     */
    JobApplication updateStatus(Long id, JobApplication.ApplicationStatus status, String reply);

    /**
     * 根据ID查找申请
     */
    JobApplication findById(Long id);

    /**
     * 根据用户查找申请记录
     */
    List<JobApplication> findByUserId(Long userId);

    /**
     * 根据职位查找申请记录
     */
    List<JobApplication> findByJobId(Long jobId);

    /**
     * 检查是否已申请
     */
    boolean hasApplied(Long userId, Long jobId);

    /**
     * 撤回申请
     */
    void withdraw(Long id, Long userId);
}
