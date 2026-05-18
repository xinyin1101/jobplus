package com.jobplus.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 公司DTO
 */
@Data
public class CompanyDto {

    private Long id;

    @NotBlank(message = "公司名称不能为空")
    private String name;

    private String description;

    private String industry;

    private String scale;

    private String website;

    private String address;

    @NotBlank(message = "所在城市不能为空")
    private String city;

    private String logo;
}
