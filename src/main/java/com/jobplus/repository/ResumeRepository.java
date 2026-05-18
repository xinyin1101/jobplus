package com.jobplus.repository;

import com.jobplus.entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 简历数据访问层
 */
@Repository
public interface ResumeRepository extends JpaRepository<Resume, Long> {

    /**
     * 根据用户ID查找简历
     */
    List<Resume> findByUserId(Long userId);

    /**
     * 根据用户ID查找默认简历
     */
    Optional<Resume> findByUserIdAndIsDefaultTrue(Long userId);

    /**
     * 根据状态查询
     */
    List<Resume> findByStatus(Resume.ResumeStatus status);

    /**
     * 根据期望职位模糊查询
     */
    List<Resume> findByExpectedPositionContainingIgnoreCase(String position);
}
