package com.jinay.springboot.leaning.mycoolapp.application;

import com.jinay.springboot.leaning.mycoolapp.repository.CompanyRepository;
import com.jinay.springboot.leaning.mycoolapp.repository.JobRepository;
import com.jinay.springboot.leaning.mycoolapp.repository.JobStatusHistoryRepository;
import com.jinay.springboot.leaning.mycoolapp.rest.company.Company;
import com.jinay.springboot.leaning.mycoolapp.rest.job.JobApplication;
import com.jinay.springboot.leaning.mycoolapp.rest.job.JobNotFoundException;
import com.jinay.springboot.leaning.mycoolapp.rest.job.dto.CreateJobRequest;
import com.jinay.springboot.leaning.mycoolapp.rest.job.dto.JobResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class JobServiceTest {

    @Mock
    private JobRepository jobRepository;

    @Mock
    private CompanyRepository companyRepository;

    @Mock
    private JobStatusHistoryRepository
            jobStatusHistoryRepository;

    @Mock
    private JobMapper jobMapper;


    private JobService jobService;


    @BeforeEach
    void setUp() {

        jobService =
                new JobService(
                        jobRepository,
                        companyRepository,
                        jobStatusHistoryRepository,
                        jobMapper
                );
    }


    @Test
    void shouldReturnJobWhenJobExists() {

        Company company =
                new Company(
                        "Google"
                );


        JobApplication job =
                new JobApplication(
                        company,
                        "Software Engineer",
                        JobApplication.JobStatus.APPLIED
                );


        JobResponse expectedResponse =
                new JobResponse(
                        1L,
                        1L,
                        "Google",
                        "Software Engineer",
                        JobApplication.JobStatus.APPLIED
                );


        when(
                jobRepository.findById(1L)
        ).thenReturn(
                Optional.of(job)
        );


        when(
                jobMapper.toResponse(job)
        ).thenReturn(
                expectedResponse
        );


        JobResponse result =
                jobService.getJob(1L);


        assertThat(result)
                .isEqualTo(
                        expectedResponse
                );
    }


    @Test
    void shouldThrowExceptionWhenJobDoesNotExist() {

        when(
                jobRepository.findById(999L)
        ).thenReturn(
                Optional.empty()
        );


        assertThatThrownBy(() ->
                jobService.getJob(999L)
        )
                .isInstanceOf(
                        JobNotFoundException.class
                )
                .hasMessage(
                        "Job with id 999 was not found"
                );
    }


    @Test
    void shouldCreateJob() {

        CreateJobRequest request =
                new CreateJobRequest(
                        1L,
                        "Software Engineer",
                        JobApplication.JobStatus.APPLIED
                );


        Company company =
                new Company(
                        "Google"
                );


        JobApplication job =
                new JobApplication(
                        company,
                        "Software Engineer",
                        JobApplication.JobStatus.APPLIED
                );


        JobResponse expectedResponse =
                new JobResponse(
                        1L,
                        1L,
                        "Google",
                        "Software Engineer",
                        JobApplication.JobStatus.APPLIED
                );


        when(
                companyRepository.findById(1L)
        ).thenReturn(
                Optional.of(company)
        );


        when(
                jobMapper.toEntity(
                        request,
                        company
                )
        ).thenReturn(job);


        when(
                jobRepository.save(job)
        ).thenReturn(job);


        when(
                jobMapper.toResponse(job)
        ).thenReturn(
                expectedResponse
        );


        JobResponse result =
                jobService.createJob(
                        request
                );


        assertThat(result)
                .isEqualTo(
                        expectedResponse
                );


        verify(jobRepository)
                .save(job);
    }
}