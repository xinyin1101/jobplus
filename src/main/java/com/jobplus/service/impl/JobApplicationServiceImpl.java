package com.jobplus.service.impl;

import com.jobplus.dto.JobApplicationDto;
import com.jobplus.entity.Job;
import com.jobplus.entity.JobApplication;
import com.jobplus.entity.Resume;
import com.jobplus.entity.User;
import com.jobplus.repository.JobApplicationRepository;
import com.jobplus.repository.JobRepository;
import com.jobplus.repository.ResumeRepository;
import com.jobplus.repository.UserRepository;
import com.jobplus.service.JobApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 职位申请服务实现类
 */
@Service
@RequiredArgsConstructor
public class JobApplicationServiceImpl implements JobApplicationService {

    private final JobApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final ResumeRepository resumeRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public JobApplication apply(JobApplicationDto applicationDto, Long userId) {
        if (hasApplied(userId, applicationDto.getJobId())) {
            throw new RuntimeException("您已经申请过该职位");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));

        Job job = jobRepository.findById(applicationDto.getJobId())
                .orElseThrow(() -> new RuntimeException("职位不存在"));

        Resume resume = resumeRepository.findById(applicationDto.getResumeId())
                .orElseThrow(() -> new RuntimeException("简历不存在"));

        JobApplication application = JobApplication.builder()
                .job(job)
                .resume(resume)
                .user(user)
                .status(JobApplication.ApplicationStatus.PENDING)
                .message(applicationDto.getMessage())
                .build();

        job.setApplyCount(job.getApplyCount() + 1);
        jobRepository.save(job);

        return applicationRepository.save(application);
    }

    @Override
    @Transactional
    public JobApplication updateStatus(Long id, JobApplication.ApplicationStatus status, String reply) {
        JobApplication application = findById(id);
        application.setStatus(status);
        application.setReply(reply);
        return applicationRepository.save(application);
    }

    @Override
    public JobApplication findById(Long id) {
        return applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("申请记录不存在"));
    }

    @Override
    public List<JobApplication> findByUserId(Long userId) {
        return applicationRepository.findByUserId(userId);
    }

    @Override
    public List<JobApplication> findByJobId(Long jobId) {
        return applicationRepository.findByJobId(jobId);
    }

    @Override
    public boolean hasApplied(Long userId, Long jobId) {
        return applicationRepository.existsByUserIdAndJobId(userId, jobId);
    }

    @Override
    @Transactional
    public void withdraw(Long id, Long userId) {
        JobApplication application = findById(id);
        if (!application.getUser().getId().equals(userId)) {
            throw new RuntimeException("无权操作");
        }
        application.setStatus(JobApplication.ApplicationStatus.WITHDRAWN);
        applicationRepository.save(application);
    }
}
