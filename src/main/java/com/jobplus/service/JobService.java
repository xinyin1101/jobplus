package com.jobplus.service;

import com.jobplus.dto.JobDto;
import com.jobplus.dto.JobSearchDto;
import com.jobplus.entity.Job;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 职位服务接口
 */
public interface JobService {

    /**
     * 创建职位
     */
    Job createJob(JobDto jobDto, Long userId);

    /**
     * 更新职位
     */
    Job updateJob(Long id, JobDto jobDto);

    /**
     * 删除职位
     */
    void deleteJob(Long id);

    /**
     * 根据ID查找职位
     */
    Job findById(Long id);

    /**
     * 分页查询所有职位
     */
    Page<Job> findAll(Pageable pageable);

    /**
     * 搜索职位
     */
    Page<Job> searchJobs(JobSearchDto searchDto, Pageable pageable);

    /**
     * 根据公司查询职位
     */
    List<Job> findByCompanyId(Long companyId);

    /**
     * 根据用户查询职位
     */
    List<Job> findByUserId(Long userId);

    /**
     * 增加浏览量
     */
    void incrementViewCount(Long jobId);
}
