package com.jinay.springboot.leaning.mycoolapp.rest.job.dto;

import java.util.List;

public record JobPageResponse(

        List<JobResponse> jobs,

        int page,

        int size,

        long totalElements,

        int totalPages,

        boolean last

) {
}
