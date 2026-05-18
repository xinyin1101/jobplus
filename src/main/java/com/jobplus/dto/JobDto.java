package com.jobplus.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 职位DTO
 */
@Data
public class JobDto {

    private Long id;

    @NotBlank(message = "职位标题不能为空")
    private String title;

    private String category;

    @NotBlank(message = "职位描述不能为空")
    private String description;

    private String requirements;

    private BigDecimal minSalary;

    private BigDecimal maxSalary;

    private String salaryRange;

    private String workType;

    private String experience;

    private String education;

    @NotBlank(message = "工作城市不能为空")
    private String city;

    private String address;

    @NotNull(message = "请选择公司")
    private Long companyId;

    private LocalDate deadline;
}
