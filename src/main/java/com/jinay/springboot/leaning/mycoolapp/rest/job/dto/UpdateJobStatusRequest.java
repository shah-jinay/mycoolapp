package com.jinay.springboot.leaning.mycoolapp.rest.job.dto;

import com.jinay.springboot.leaning.mycoolapp.rest.job.JobApplication.JobStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateJobStatusRequest(

        @NotNull(message = "Status is required")
        JobStatus status

) {
}