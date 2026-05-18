package com.jobplus.service.impl;

import com.jobplus.dto.ResumeDto;
import com.jobplus.entity.Resume;
import com.jobplus.entity.User;
import com.jobplus.repository.ResumeRepository;
import com.jobplus.repository.UserRepository;
import com.jobplus.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 简历服务实现类
 */
@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository resumeRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public Resume createResume(ResumeDto resumeDto, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));

        Resume resume = Resume.builder()
                .title(resumeDto.getTitle())
                .user(user)
                .realName(resumeDto.getRealName())
                .gender(resumeDto.getGender())
                .birthDate(resumeDto.getBirthDate())
                .phone(resumeDto.getPhone())
                .email(resumeDto.getEmail())
                .address(resumeDto.getAddress())
                .city(resumeDto.getCity())
                .workExperience(resumeDto.getWorkExperience())
                .education(resumeDto.getEducation())
                .school(resumeDto.getSchool())
                .major(resumeDto.getMajor())
                .selfEvaluation(resumeDto.getSelfEvaluation())
                .workHistory(resumeDto.getWorkHistory())
                .projectExperience(resumeDto.getProjectExperience())
                .skills(resumeDto.getSkills())
                .expectedPosition(resumeDto.getExpectedPosition())
                .expectedCity(resumeDto.getExpectedCity())
                .expectedSalary(resumeDto.getExpectedSalary())
                .status(Resume.ResumeStatus.PUBLIC)
                .isDefault(true)
                .build();

        List<Resume> existingResumes = resumeRepository.findByUserId(userId);
        if (!existingResumes.isEmpty()) {
            existingResumes.forEach(r -> r.setIsDefault(false));
            resumeRepository.saveAll(existingResumes);
        }

        return resumeRepository.save(resume);
    }

    @Override
    @Transactional
    public Resume updateResume(Long id, ResumeDto resumeDto) {
        Resume resume = findById(id);

        resume.setTitle(resumeDto.getTitle());
        resume.setRealName(resumeDto.getRealName());
        resume.setGender(resumeDto.getGender());
        resume.setBirthDate(resumeDto.getBirthDate());
        resume.setPhone(resumeDto.getPhone());
        resume.setEmail(resumeDto.getEmail());
        resume.setAddress(resumeDto.getAddress());
        resume.setCity(resumeDto.getCity());
        resume.setWorkExperience(resumeDto.getWorkExperience());
        resume.setEducation(resumeDto.getEducation());
        resume.setSchool(resumeDto.getSchool());
        resume.setMajor(resumeDto.getMajor());
        resume.setSelfEvaluation(resumeDto.getSelfEvaluation());
        resume.setWorkHistory(resumeDto.getWorkHistory());
        resume.setProjectExperience(resumeDto.getProjectExperience());
        resume.setSkills(resumeDto.getSkills());
        resume.setExpectedPosition(resumeDto.getExpectedPosition());
        resume.setExpectedCity(resumeDto.getExpectedCity());
        resume.setExpectedSalary(resumeDto.getExpectedSalary());

        if (resumeDto.getStatus() != null) {
            resume.setStatus(Resume.ResumeStatus.valueOf(resumeDto.getStatus()));
        }

        return resumeRepository.save(resume);
    }

    @Override
    @Transactional
    public void deleteResume(Long id) {
        resumeRepository.deleteById(id);
    }

    @Override
    public Resume findById(Long id) {
        return resumeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("简历不存在"));
    }

    @Override
    public List<Resume> findByUserId(Long userId) {
        return resumeRepository.findByUserId(userId);
    }

    @Override
    public Resume getDefaultResume(Long userId) {
        return resumeRepository.findByUserIdAndIsDefaultTrue(userId)
                .orElseThrow(() -> new RuntimeException("默认简历不存在"));
    }

    @Override
    @Transactional
    public void setDefaultResume(Long resumeId, Long userId) {
        List<Resume> resumes = resumeRepository.findByUserId(userId);
        resumes.forEach(r -> r.setIsDefault(r.getId().equals(resumeId)));
        resumeRepository.saveAll(resumes);
    }
}
