package com.jobplus.controller;

import com.jobplus.dto.JobDto;
import com.jobplus.dto.JobSearchDto;
import com.jobplus.entity.Job;
import com.jobplus.entity.User;
import com.jobplus.service.JobService;
import com.jobplus.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;
import java.util.List;

/**
 * 职位控制器
 */
@Controller
@RequiredArgsConstructor
public class JobController {

    private final JobService jobService;
    private final UserService userService;

    /**
     * 职位列表
     */
    @GetMapping("/jobs")
    public String list(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "10") int size,
                       @ModelAttribute JobSearchDto searchDto,
                       Model model) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Job> jobPage;

        if (searchDto.getKeyword() != null || searchDto.getCity() != null) {
            jobPage = jobService.searchJobs(searchDto, pageable);
        } else {
            jobPage = jobService.findAll(pageable);
        }

        model.addAttribute("jobs", jobPage);
        model.addAttribute("search", searchDto);
        return "job/list";
    }

    /**
     * 职位详情
     */
    @GetMapping("/jobs/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Job job = jobService.findById(id);
        jobService.incrementViewCount(id);
        model.addAttribute("job", job);
        return "job/detail";
    }

    /**
     * 发布职位页面
     */
    @GetMapping("/job/post")
    public String postForm(Model model) {
        model.addAttribute("job", new JobDto());
        return "job/form";
    }

    /**
     * 发布职位
     */
    @PostMapping("/job/post")
    public String post(@Valid @ModelAttribute("job") JobDto jobDto,
                      BindingResult result,
                      Authentication authentication,
                      Model model,
                      RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "job/form";
        }

        try {
            User user = userService.findByUsername(authentication.getName());
            jobService.createJob(jobDto, user.getId());
            redirectAttributes.addFlashAttribute("success", "职位发布成功");
            return "redirect:/jobs";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "job/form";
        }
    }

    /**
     * 编辑职位页面
     */
    @GetMapping("/job/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Job job = jobService.findById(id);
        JobDto jobDto = new JobDto();
        jobDto.setId(job.getId());
        jobDto.setTitle(job.getTitle());
        jobDto.setDescription(job.getDescription());
        jobDto.setRequirements(job.getRequirements());
        jobDto.setCity(job.getCity());
        jobDto.setAddress(job.getAddress());
        jobDto.setMinSalary(job.getMinSalary());
        jobDto.setMaxSalary(job.getMaxSalary());
        jobDto.setExperience(job.getExperience());
        jobDto.setEducation(job.getEducation());
        model.addAttribute("job", jobDto);
        return "job/form";
    }

    /**
     * 更新职位
     */
    @PostMapping("/job/edit/{id}")
    public String edit(@PathVariable Long id,
                      @Valid @ModelAttribute("job") JobDto jobDto,
                      BindingResult result,
                      Model model,
                      RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "job/form";
        }

        try {
            jobService.updateJob(id, jobDto);
            redirectAttributes.addFlashAttribute("success", "职位更新成功");
            return "redirect:/jobs";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "job/form";
        }
    }

    /**
     * 删除职位
     */
    @PostMapping("/job/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            jobService.deleteJob(id);
            redirectAttributes.addFlashAttribute("success", "职位删除成功");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/jobs";
    }

    /**
     * 我的职位
     */
    @GetMapping("/job/my-jobs")
    public String myJobs(Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName());
        List<Job> jobs = jobService.findByUserId(user.getId());
        model.addAttribute("jobs", jobs);
        return "job/my-jobs";
    }
}
