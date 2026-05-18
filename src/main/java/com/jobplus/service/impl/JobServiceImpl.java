package com.jobplus.service.impl;

import com.jobplus.dto.JobDto;
import com.jobplus.dto.JobSearchDto;
import com.jobplus.entity.Company;
import com.jobplus.entity.Job;
import com.jobplus.entity.User;
import com.jobplus.repository.CompanyRepository;
import com.jobplus.repository.JobRepository;
import com.jobplus.repository.UserRepository;
import com.jobplus.service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

/**
 * 职位服务实现类
 */
@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;
    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public Job createJob(JobDto jobDto, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));

        Company company = companyRepository.findById(jobDto.getCompanyId())
                .orElseThrow(() -> new RuntimeException("公司不存在"));

        Job job = Job.builder()
                .title(jobDto.getTitle())
                .category(jobDto.getCategory())
                .description(jobDto.getDescription())
                .requirements(jobDto.getRequirements())
                .minSalary(jobDto.getMinSalary())
                .maxSalary(jobDto.getMaxSalary())
                .salaryRange(jobDto.getSalaryRange())
                .workType(jobDto.getWorkType())
                .experience(jobDto.getExperience())
                .education(jobDto.getEducation())
                .city(jobDto.getCity())
                .address(jobDto.getAddress())
                .company(company)
                .user(user)
                .status(Job.JobStatus.ACTIVE)
                .deadline(jobDto.getDeadline())
                .build();

        return jobRepository.save(job);
    }

    @Override
    @Transactional
    public Job updateJob(Long id, JobDto jobDto) {
        Job job = findById(id);

        job.setTitle(jobDto.getTitle());
        job.setCategory(jobDto.getCategory());
        job.setDescription(jobDto.getDescription());
        job.setRequirements(jobDto.getRequirements());
        job.setMinSalary(jobDto.getMinSalary());
        job.setMaxSalary(jobDto.getMaxSalary());
        job.setSalaryRange(jobDto.getSalaryRange());
        job.setWorkType(jobDto.getWorkType());
        job.setExperience(jobDto.getExperience());
        job.setEducation(jobDto.getEducation());
        job.setCity(jobDto.getCity());
        job.setAddress(jobDto.getAddress());
        job.setDeadline(jobDto.getDeadline());

        return jobRepository.save(job);
    }

    @Override
    @Transactional
    public void deleteJob(Long id) {
        Job job = findById(id);
        job.setStatus(Job.JobStatus.DELETED);
        jobRepository.save(job);
    }

    @Override
    public Job findById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("职位不存在"));
    }

    @Override
    public Page<Job> findAll(Pageable pageable) {
        return jobRepository.findByStatus(Job.JobStatus.ACTIVE, pageable);
    }

    @Override
    public Page<Job> searchJobs(JobSearchDto searchDto, Pageable pageable) {
        Specification<Job> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.equal(root.get("status"), Job.JobStatus.ACTIVE));

            if (searchDto.getKeyword() != null && !searchDto.getKeyword().isEmpty()) {
                predicates.add(cb.like(cb.lower(root.get("title")),
                        "%" + searchDto.getKeyword().toLowerCase() + "%"));
            }

            if (searchDto.getCity() != null && !searchDto.getCity().isEmpty()) {
                predicates.add(cb.equal(root.get("city"), searchDto.getCity()));
            }

            if (searchDto.getCategory() != null && !searchDto.getCategory().isEmpty()) {
                predicates.add(cb.equal(root.get("category"), searchDto.getCategory()));
            }

            if (searchDto.getExperience() != null && !searchDto.getExperience().isEmpty()) {
                predicates.add(cb.equal(root.get("experience"), searchDto.getExperience()));
            }

            if (searchDto.getEducation() != null && !searchDto.getEducation().isEmpty()) {
                predicates.add(cb.equal(root.get("education"), searchDto.getEducation()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        return jobRepository.findAll(spec, pageable);
    }

    @Override
    public List<Job> findByCompanyId(Long companyId) {
        return jobRepository.findByCompanyId(companyId);
    }

    @Override
    public List<Job> findByUserId(Long userId) {
        return jobRepository.findByUserId(userId);
    }

    @Override
    @Transactional
    public void incrementViewCount(Long jobId) {
        Job job = findById(jobId);
        job.setViewCount(job.getViewCount() + 1);
        jobRepository.save(job);
    }
}
