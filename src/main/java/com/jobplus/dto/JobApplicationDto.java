package com.jobplus.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 职位申请DTO
 */
@Data
public class JobApplicationDto {

    private Long id;

    @NotNull(message = "请选择职位")
    private Long jobId;

    @NotNull(message = "请选择简历")
    private Long resumeId;

    private String message;
}
