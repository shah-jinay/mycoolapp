package com.jinay.springboot.leaning.mycoolapp.application;

import com.jinay.springboot.leaning.mycoolapp.repository.CompanyRepository;
import com.jinay.springboot.leaning.mycoolapp.repository.JobRepository;
import com.jinay.springboot.leaning.mycoolapp.repository.JobStatusHistoryRepository;
import com.jinay.springboot.leaning.mycoolapp.rest.company.Company;
import com.jinay.springboot.leaning.mycoolapp.rest.company.CompanyNotFoundException;
import com.jinay.springboot.leaning.mycoolapp.rest.job.JobApplication;
import com.jinay.springboot.leaning.mycoolapp.rest.job.JobNotFoundException;
import com.jinay.springboot.leaning.mycoolapp.rest.job.JobStatusHistory;
import com.jinay.springboot.leaning.mycoolapp.rest.job.dto.CreateJobRequest;
import com.jinay.springboot.leaning.mycoolapp.rest.job.dto.JobPageResponse;
import com.jinay.springboot.leaning.mycoolapp.rest.job.dto.JobResponse;
import com.jinay.springboot.leaning.mycoolapp.rest.job.dto.JobStatusHistoryResponse;
import com.jinay.springboot.leaning.mycoolapp.rest.job.dto.UpdateJobStatusRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
public class JobService {

    private final JobRepository jobRepository;

    private final CompanyRepository companyRepository;

    private final JobStatusHistoryRepository
            jobStatusHistoryRepository;

    private final JobMapper jobMapper;


    public JobService(
            JobRepository jobRepository,
            CompanyRepository companyRepository,
            JobStatusHistoryRepository jobStatusHistoryRepository,
            JobMapper jobMapper
    ) {

        this.jobRepository = jobRepository;

        this.companyRepository =
                companyRepository;

        this.jobStatusHistoryRepository =
                jobStatusHistoryRepository;

        this.jobMapper = jobMapper;
    }


    public JobPageResponse getJobs(
            JobApplication.JobStatus status,
            int page,
            int size,
            String sortBy,
            String direction
    ) {

        Sort sort;

        if (direction.equalsIgnoreCase("desc")) {

            sort = Sort
                    .by(sortBy)
                    .descending();

        } else {

            sort = Sort
                    .by(sortBy)
                    .ascending();
        }


        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        sort
                );


        Page<JobApplication> jobPage;

        if (status == null) {

            jobPage =
                    jobRepository.findAll(
                            pageable
                    );

        } else {

            jobPage =
                    jobRepository.findByStatus(
                            status,
                            pageable
                    );
        }


        List<JobResponse> jobs =
                jobPage
                        .getContent()
                        .stream()
                        .map(jobMapper::toResponse)
                        .toList();


        return new JobPageResponse(
                jobs,
                jobPage.getNumber(),
                jobPage.getSize(),
                jobPage.getTotalElements(),
                jobPage.getTotalPages(),
                jobPage.isLast()
        );
    }


    public JobResponse getJob(Long id) {

        JobApplication job =
                findJob(id);

        return jobMapper.toResponse(job);
    }


    public JobResponse createJob(
            CreateJobRequest request
    ) {

        Company company =
                findCompany(
                        request.companyId()
                );


        JobApplication job =
                jobMapper.toEntity(
                        request,
                        company
                );


        JobApplication savedJob =
                jobRepository.save(job);


        return jobMapper.toResponse(
                savedJob
        );
    }


    @Transactional
    public JobResponse updateJob(
            Long id,
            CreateJobRequest request
    ) {

        JobApplication existingJob =
                findJob(id);


        Company company =
                findCompany(
                        request.companyId()
                );


        existingJob.setCompany(company);

        existingJob.setPosition(
                request.position()
        );

        existingJob.setStatus(
                request.status()
        );


        return jobMapper.toResponse(
                existingJob
        );
    }


    @Transactional
    public JobResponse updateJobStatus(
            Long id,
            UpdateJobStatusRequest request
    ) {

        JobApplication job =
                findJob(id);


        JobApplication.JobStatus oldStatus =
                job.getStatus();


        job.setStatus(
                request.status()
        );


        JobStatusHistory history =
                new JobStatusHistory(
                        job,
                        oldStatus,
                        request.status(),
                        Instant.now()
                );


        jobStatusHistoryRepository.save(
                history
        );


        return jobMapper.toResponse(
                job
        );
    }


    public List<JobStatusHistoryResponse>
    getJobHistory(Long id) {

        findJob(id);


        return jobStatusHistoryRepository
                .findByJob_IdOrderByChangedAtDesc(
                        id
                )
                .stream()
                .map(
                        jobMapper::toHistoryResponse
                )
                .toList();
    }


    public void deleteJob(Long id) {

        JobApplication job =
                findJob(id);

        jobRepository.delete(job);
    }


    private JobApplication findJob(
            Long id
    ) {

        return jobRepository
                .findById(id)
                .orElseThrow(() ->
                        new JobNotFoundException(id)
                );
    }


    private Company findCompany(
            Long id
    ) {

        return companyRepository
                .findById(id)
                .orElseThrow(() ->
                        new CompanyNotFoundException(id)
                );
    }
}