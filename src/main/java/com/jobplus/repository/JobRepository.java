package com.jobplus.repository;

import com.jobplus.entity.Job;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 职位数据访问层
 */
@Repository
public interface JobRepository extends JpaRepository<Job, Long>, JpaSpecificationExecutor<Job> {

    /**
     * 根据公司ID查询职位
     */
    List<Job> findByCompanyId(Long companyId);

    /**
     * 根据用户ID查询职位
     */
    List<Job> findByUserId(Long userId);

    /**
     * 根据状态查询职位
     */
    List<Job> findByStatus(Job.JobStatus status);

    /**
     * 根据状态查询职位（分页）
     */
    Page<Job> findByStatus(Job.JobStatus status, Pageable pageable);

    /**
     * 根据城市和状态查询
     */
    List<Job> findByCityAndStatus(String city, Job.JobStatus status);

    /**
     * 根据标题模糊查询
     */
    List<Job> findByTitleContainingIgnoreCaseAndStatus(String title, Job.JobStatus status);

    /**
     * 根据分类查询
     */
    List<Job> findByCategoryAndStatus(String category, Job.JobStatus status);
}
