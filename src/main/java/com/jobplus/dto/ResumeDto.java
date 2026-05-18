package com.jobplus.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.time.LocalDate;

/**
 * 简历DTO
 */
@Data
public class ResumeDto {

    private Long id;

    @NotBlank(message = "简历标题不能为空")
    private String title;

    private String realName;

    private String gender;

    private LocalDate birthDate;

    private String phone;

    private String email;

    private String address;

    private String city;

    private String workExperience;

    private String education;

    private String school;

    private String major;

    private String selfEvaluation;

    private String workHistory;

    private String projectExperience;

    private String skills;

    private String expectedPosition;

    private String expectedCity;

    private String expectedSalary;

    private String status;

    private Boolean isDefault;
}
