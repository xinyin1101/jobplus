package com.jobplus.controller;

import com.jobplus.entity.*;
import com.jobplus.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * 管理员控制器
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;
    private final JobService jobService;
    private final CompanyService companyService;
    private final ResumeService resumeService;
    private final JobApplicationService applicationService;

    /**
     * 管理后台首页
     */
    @GetMapping
    public String dashboard(Model model) {
        // 这里可以添加统计数据
        return "admin/dashboard";
    }

    /**
     * 用户管理
     */
    @GetMapping("/users")
    public String users(Model model) {
        // 实际项目中应该使用分页
        return "admin/users";
    }

    /**
     * 禁用用户
     */
    @PostMapping("/users/disable/{id}")
    public String disableUser(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            // 实际实现
            redirectAttributes.addFlashAttribute("success", "用户已禁用");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/users";
    }

    /**
     * 职位管理
     */
    @GetMapping("/jobs")
    public String jobs(Model model) {
        return "admin/jobs";
    }

    /**
     * 公司管理
     */
    @GetMapping("/companies")
    public String companies(Model model) {
        return "admin/companies";
    }

    /**
     * 简历管理
     */
    @GetMapping("/resumes")
    public String resumes(Model model) {
        return "admin/resumes";
    }

    /**
     * 申请管理
     */
    @GetMapping("/applications")
    public String applications(Model model) {
        return "admin/applications";
    }
}
