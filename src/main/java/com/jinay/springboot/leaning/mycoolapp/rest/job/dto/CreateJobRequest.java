package com.jinay.springboot.leaning.mycoolapp.rest.job.dto;

import com.jinay.springboot.leaning.mycoolapp.rest.job.JobApplication.JobStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateJobRequest(

        @NotNull(message = "Company id is required")
        Long companyId,

        @NotBlank(message = "Position is required")
        String position,

        @NotNull(message = "Status is required")
        JobStatus status

) {
}