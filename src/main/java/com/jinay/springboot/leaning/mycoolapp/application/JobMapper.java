package com.jinay.springboot.leaning.mycoolapp.application;

import com.jinay.springboot.leaning.mycoolapp.rest.company.Company;
import com.jinay.springboot.leaning.mycoolapp.rest.job.JobApplication;
import com.jinay.springboot.leaning.mycoolapp.rest.job.JobStatusHistory;
import com.jinay.springboot.leaning.mycoolapp.rest.job.dto.CreateJobRequest;
import com.jinay.springboot.leaning.mycoolapp.rest.job.dto.JobResponse;
import com.jinay.springboot.leaning.mycoolapp.rest.job.dto.JobStatusHistoryResponse;
import org.springframework.stereotype.Component;

@Component
public class JobMapper {

    public JobApplication toEntity(
            CreateJobRequest request,
            Company company
    ) {

        return new JobApplication(
                company,
                request.position(),
                request.status()
        );
    }


    public JobResponse toResponse(
            JobApplication job
    ) {

        return new JobResponse(
                job.getId(),
                job.getCompany().getId(),
                job.getCompany().getName(),
                job.getPosition(),
                job.getStatus()
        );
    }


    public JobStatusHistoryResponse toHistoryResponse(
            JobStatusHistory history
    ) {

        return new JobStatusHistoryResponse(
                history.getId(),
                history.getOldStatus(),
                history.getNewStatus(),
                history.getChangedAt()
        );
    }
}