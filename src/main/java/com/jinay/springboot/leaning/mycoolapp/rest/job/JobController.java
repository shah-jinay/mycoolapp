package com.jinay.springboot.leaning.mycoolapp.rest.job;

import com.jinay.springboot.leaning.mycoolapp.application.JobService;
import com.jinay.springboot.leaning.mycoolapp.rest.job.dto.CreateJobRequest;
import com.jinay.springboot.leaning.mycoolapp.rest.job.dto.JobPageResponse;
import com.jinay.springboot.leaning.mycoolapp.rest.job.dto.JobResponse;
import com.jinay.springboot.leaning.mycoolapp.rest.job.dto.JobStatusHistoryResponse;
import com.jinay.springboot.leaning.mycoolapp.rest.job.dto.UpdateJobStatusRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;


@RestController
@RequestMapping("/jobs")
public class JobController {

    private final JobService jobService;


    public JobController(
            JobService jobService
    ) {
        this.jobService = jobService;
    }


    @GetMapping
    public JobPageResponse getJobs(

            @RequestParam(required = false)
            JobApplication.JobStatus status,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "5")
            int size,

            @RequestParam(defaultValue = "id")
            String sortBy,

            @RequestParam(defaultValue = "asc")
            String direction

    ) {

        return jobService.getJobs(
                status,
                page,
                size,
                sortBy,
                direction
        );
    }


    @GetMapping("/{id}")
    public JobResponse getJob(
            @PathVariable Long id
    ) {

        return jobService.getJob(id);
    }


    @GetMapping("/{id}/history")
    public List<JobStatusHistoryResponse>
    getJobHistory(
            @PathVariable Long id
    ) {

        return jobService.getJobHistory(id);
    }


    @PostMapping
    public ResponseEntity<JobResponse> createJob(

            @Valid
            @RequestBody
            CreateJobRequest request

    ) {

        JobResponse createdJob =
                jobService.createJob(request);


        URI location =
                ServletUriComponentsBuilder
                        .fromCurrentRequest()
                        .path("/{id}")
                        .buildAndExpand(
                                createdJob.id()
                        )
                        .toUri();


        return ResponseEntity
                .created(location)
                .body(createdJob);
    }


    @PutMapping("/{id}")
    public JobResponse updateJob(

            @PathVariable Long id,

            @Valid
            @RequestBody
            CreateJobRequest request

    ) {

        return jobService.updateJob(
                id,
                request
        );
    }


    @PatchMapping("/{id}/status")
    public JobResponse updateJobStatus(

            @PathVariable Long id,

            @Valid
            @RequestBody
            UpdateJobStatusRequest request

    ) {

        return jobService.updateJobStatus(
                id,
                request
        );
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJob(
            @PathVariable Long id
    ) {

        jobService.deleteJob(id);


        return ResponseEntity
                .noContent()
                .build();
    }
}