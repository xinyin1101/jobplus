package com.jobplus.dto;

import lombok.Data;

/**
 * 职位搜索DTO
 */
@Data
public class JobSearchDto {

    private String keyword;
    private String city;
    private String category;
    private String experience;
    private String education;
    private String salaryRange;
    private String workType;
}
