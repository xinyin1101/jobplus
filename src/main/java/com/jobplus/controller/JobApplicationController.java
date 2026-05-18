package com.jobplus.controller;

import com.jobplus.dto.JobApplicationDto;
import com.jobplus.entity.Job;
import com.jobplus.entity.JobApplication;
import com.jobplus.entity.Resume;
import com.jobplus.entity.User;
import com.jobplus.service.JobApplicationService;
import com.jobplus.service.JobService;
import com.jobplus.service.ResumeService;
import com.jobplus.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;
import java.util.List;

/**
 * 职位申请控制器
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/applications")
public class JobApplicationController {

    private final JobApplicationService applicationService;
    private final JobService jobService;
    private final ResumeService resumeService;
    private final UserService userService;

    /**
     * 我的申请列表
     */
    @GetMapping
    public String myApplications(Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName());
        List<JobApplication> applications = applicationService.findByUserId(user.getId());
        model.addAttribute("applications", applications);
        return "application/list";
    }

    /**
     * 申请职位页面
     */
    @GetMapping("/apply/{jobId}")
    public String applyForm(@PathVariable Long jobId, Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName());
        Job job = jobService.findById(jobId);
        List<Resume> resumes = resumeService.findByUserId(user.getId());

        if (resumes.isEmpty()) {
            model.addAttribute("error", "请先创建简历");
            return "redirect:/resumes/create";
        }

        JobApplicationDto applicationDto = new JobApplicationDto();
        applicationDto.setJobId(jobId);

        model.addAttribute("job", job);
        model.addAttribute("resumes", resumes);
        model.addAttribute("application", applicationDto);
        return "application/form";
    }

    /**
     * 提交申请
     */
    @PostMapping("/apply")
    public String apply(@Valid @ModelAttribute("application") JobApplicationDto applicationDto,
                       BindingResult result,
                       Authentication authentication,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "application/form";
        }

        try {
            User user = userService.findByUsername(authentication.getName());
            applicationService.apply(applicationDto, user.getId());
            redirectAttributes.addFlashAttribute("success", "职位申请成功");
            return "redirect:/applications";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/jobs";
        }
    }

    /**
     * 撤回申请
     */
    @PostMapping("/withdraw/{id}")
    public String withdraw(@PathVariable Long id,
                          Authentication authentication,
                          RedirectAttributes redirectAttributes) {
        try {
            User user = userService.findByUsername(authentication.getName());
            applicationService.withdraw(id, user.getId());
            redirectAttributes.addFlashAttribute("success", "申请已撤回");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/applications";
    }

    /**
     * 职位申请列表（招聘方查看）
     */
    @GetMapping("/job/{jobId}")
    public String jobApplications(@PathVariable Long jobId, Model model) {
        List<JobApplication> applications = applicationService.findByJobId(jobId);
        model.addAttribute("applications", applications);
        return "application/job-list";
    }

    /**
     * 更新申请状态
     */
    @PostMapping("/update-status/{id}")
    public String updateStatus(@PathVariable Long id,
                              @RequestParam String status,
                              @RequestParam(required = false) String reply,
                              RedirectAttributes redirectAttributes) {
        try {
            JobApplication.ApplicationStatus applicationStatus =
                    JobApplication.ApplicationStatus.valueOf(status);
            applicationService.updateStatus(id, applicationStatus, reply);
            redirectAttributes.addFlashAttribute("success", "状态更新成功");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/applications";
    }
}
