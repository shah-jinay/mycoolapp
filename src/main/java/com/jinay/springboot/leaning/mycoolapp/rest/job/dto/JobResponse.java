package com.jinay.springboot.leaning.mycoolapp.rest.job.dto;

import com.jinay.springboot.leaning.mycoolapp.rest.job.JobApplication.JobStatus;

public record JobResponse(

        Long id,

        Long companyId,

        String companyName,

        String position,

        JobStatus status

) {
}