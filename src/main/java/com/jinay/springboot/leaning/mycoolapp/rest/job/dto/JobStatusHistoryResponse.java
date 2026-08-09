package com.jinay.springboot.leaning.mycoolapp.rest.job.dto;

import com.jinay.springboot.leaning.mycoolapp.rest.job.JobApplication.JobStatus;

import java.time.Instant;

public record JobStatusHistoryResponse(

        Long id,

        JobStatus oldStatus,

        JobStatus newStatus,

        Instant changedAt

) {
}