package com.jobplus.controller;

import com.jobplus.dto.CompanyDto;
import com.jobplus.entity.Company;
import com.jobplus.entity.User;
import com.jobplus.service.CompanyService;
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
 * 公司控制器
 */
@Controller
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;
    private final UserService userService;

    /**
     * 公司列表
     */
    @GetMapping("/companies")
    public String list(Model model) {
        List<Company> companies = companyService.findAll();
        model.addAttribute("companies", companies);
        return "company/list";
    }

    /**
     * 公司详情
     */
    @GetMapping("/companies/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Company company = companyService.findById(id);
        model.addAttribute("company", company);
        return "company/detail";
    }

    /**
     * 创建公司页面
     */
    @GetMapping("/company/create")
    public String createForm(Model model) {
        model.addAttribute("company", new CompanyDto());
        return "company/form";
    }

    /**
     * 创建公司
     */
    @PostMapping("/company/create")
    public String create(@Valid @ModelAttribute("company") CompanyDto companyDto,
                        BindingResult result,
                        Authentication authentication,
                        Model model,
                        RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "company/form";
        }

        try {
            User user = userService.findByUsername(authentication.getName());
            companyService.createCompany(companyDto, user.getId());
            redirectAttributes.addFlashAttribute("success", "公司创建成功");
            return "redirect:/companies";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "company/form";
        }
    }

    /**
     * 编辑公司页面
     */
    @GetMapping("/company/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Company company = companyService.findById(id);
        CompanyDto companyDto = convertToDto(company);
        model.addAttribute("company", companyDto);
        return "company/form";
    }

    /**
     * 更新公司
     */
    @PostMapping("/company/edit/{id}")
    public String edit(@PathVariable Long id,
                      @Valid @ModelAttribute("company") CompanyDto companyDto,
                      BindingResult result,
                      Model model,
                      RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "company/form";
        }

        try {
            companyService.updateCompany(id, companyDto);
            redirectAttributes.addFlashAttribute("success", "公司信息更新成功");
            return "redirect:/companies";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "company/form";
        }
    }

    /**
     * 删除公司
     */
    @PostMapping("/company/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            companyService.deleteCompany(id);
            redirectAttributes.addFlashAttribute("success", "公司删除成功");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/companies";
    }

    /**
     * 我的公司
     */
    @GetMapping("/company/my-companies")
    public String myCompanies(Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName());
        List<Company> companies = companyService.findByUserId(user.getId());
        model.addAttribute("companies", companies);
        return "company/my-companies";
    }

    private CompanyDto convertToDto(Company company) {
        CompanyDto dto = new CompanyDto();
        dto.setId(company.getId());
        dto.setName(company.getName());
        dto.setDescription(company.getDescription());
        dto.setIndustry(company.getIndustry());
        dto.setScale(company.getScale());
        dto.setWebsite(company.getWebsite());
        dto.setAddress(company.getAddress());
        dto.setCity(company.getCity());
        dto.setLogo(company.getLogo());
        return dto;
    }
}
