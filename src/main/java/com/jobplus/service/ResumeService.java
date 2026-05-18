package com.jobplus.service;

import com.jobplus.dto.ResumeDto;
import com.jobplus.entity.Resume;

import java.util.List;

/**
 * 简历服务接口
 */
public interface ResumeService {

    /**
     * 创建简历
     */
    Resume createResume(ResumeDto resumeDto, Long userId);

    /**
     * 更新简历
     */
    Resume updateResume(Long id, ResumeDto resumeDto);

    /**
     * 删除简历
     */
    void deleteResume(Long id);

    /**
     * 根据ID查找简历
     */
    Resume findById(Long id);

    /**
     * 根据用户查找简历列表
     */
    List<Resume> findByUserId(Long userId);

    /**
     * 获取用户默认简历
     */
    Resume getDefaultResume(Long userId);

    /**
     * 设置默认简历
     */
    void setDefaultResume(Long resumeId, Long userId);
}
