package com.jobplus.controller;

import com.jobplus.dto.ResumeDto;
import com.jobplus.entity.Resume;
import com.jobplus.entity.User;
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
 * 简历控制器
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/resumes")
public class ResumeController {

    private final ResumeService resumeService;
    private final UserService userService;

    /**
     * 简历列表
     */
    @GetMapping
    public String list(Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName());
        List<Resume> resumes = resumeService.findByUserId(user.getId());
        model.addAttribute("resumes", resumes);
        return "resume/list";
    }

    /**
     * 创建简历页面
     */
    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("resume", new ResumeDto());
        return "resume/form";
    }

    /**
     * 创建简历
     */
    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("resume") ResumeDto resumeDto,
                        BindingResult result,
                        Authentication authentication,
                        Model model,
                        RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "resume/form";
        }

        try {
            User user = userService.findByUsername(authentication.getName());
            resumeService.createResume(resumeDto, user.getId());
            redirectAttributes.addFlashAttribute("success", "简历创建成功");
            return "redirect:/resumes";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "resume/form";
        }
    }

    /**
     * 编辑简历页面
     */
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Resume resume = resumeService.findById(id);
        ResumeDto resumeDto = convertToDto(resume);
        model.addAttribute("resume", resumeDto);
        return "resume/form";
    }

    /**
     * 更新简历
     */
    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
                      @Valid @ModelAttribute("resume") ResumeDto resumeDto,
                      BindingResult result,
                      Model model,
                      RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "resume/form";
        }

        try {
            resumeService.updateResume(id, resumeDto);
            redirectAttributes.addFlashAttribute("success", "简历更新成功");
            return "redirect:/resumes";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "resume/form";
        }
    }

    /**
     * 删除简历
     */
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            resumeService.deleteResume(id);
            redirectAttributes.addFlashAttribute("success", "简历删除成功");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/resumes";
    }

    /**
     * 设置默认简历
     */
    @PostMapping("/set-default/{id}")
    public String setDefault(@PathVariable Long id,
                            Authentication authentication,
                            RedirectAttributes redirectAttributes) {
        try {
            User user = userService.findByUsername(authentication.getName());
            resumeService.setDefaultResume(id, user.getId());
            redirectAttributes.addFlashAttribute("success", "默认简历设置成功");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/resumes";
    }

    private ResumeDto convertToDto(Resume resume) {
        ResumeDto dto = new ResumeDto();
        dto.setId(resume.getId());
        dto.setTitle(resume.getTitle());
        dto.setRealName(resume.getRealName());
        dto.setGender(resume.getGender());
        dto.setBirthDate(resume.getBirthDate());
        dto.setPhone(resume.getPhone());
        dto.setEmail(resume.getEmail());
        dto.setAddress(resume.getAddress());
        dto.setCity(resume.getCity());
        dto.setWorkExperience(resume.getWorkExperience());
        dto.setEducation(resume.getEducation());
        dto.setSchool(resume.getSchool());
        dto.setMajor(resume.getMajor());
        dto.setSelfEvaluation(resume.getSelfEvaluation());
        dto.setWorkHistory(resume.getWorkHistory());
        dto.setProjectExperience(resume.getProjectExperience());
        dto.setSkills(resume.getSkills());
        dto.setExpectedPosition(resume.getExpectedPosition());
        dto.setExpectedCity(resume.getExpectedCity());
        dto.setExpectedSalary(resume.getExpectedSalary());
        dto.setStatus(resume.getStatus().name());
        dto.setIsDefault(resume.getIsDefault());
        return dto;
    }
}
