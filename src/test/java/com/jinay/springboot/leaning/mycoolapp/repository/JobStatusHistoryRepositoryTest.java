package com.jinay.springboot.leaning.mycoolapp.repository;

import com.jinay.springboot.leaning.mycoolapp.rest.company.Company;
import com.jinay.springboot.leaning.mycoolapp.rest.job.JobApplication;
import com.jinay.springboot.leaning.mycoolapp.rest.job.JobStatusHistory;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class JobStatusHistoryRepositoryTest {

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private JobStatusHistoryRepository
            jobStatusHistoryRepository;


    @Test
    void shouldReturnHistoryNewestFirst() {

        // ARRANGE

        Company google =
                companyRepository.save(
                        new Company("Google")
                );


        JobApplication job =
                jobRepository.save(
                        new JobApplication(
                                google,
                                "Software Engineer",
                                JobApplication.JobStatus.OFFER
                        )
                );


        JobStatusHistory firstChange =
                new JobStatusHistory(
                        job,
                        JobApplication.JobStatus.APPLIED,
                        JobApplication.JobStatus.INTERVIEW,
                        Instant.parse(
                                "2026-08-07T10:00:00Z"
                        )
                );


        JobStatusHistory secondChange =
                new JobStatusHistory(
                        job,
                        JobApplication.JobStatus.INTERVIEW,
                        JobApplication.JobStatus.OFFER,
                        Instant.parse(
                                "2026-08-07T11:00:00Z"
                        )
                );


        jobStatusHistoryRepository.save(
                firstChange
        );


        jobStatusHistoryRepository.save(
                secondChange
        );


        // ACT

        List<JobStatusHistory> result =
                jobStatusHistoryRepository
                        .findByJob_IdOrderByChangedAtDesc(
                                job.getId()
                        );


        // ASSERT

        assertThat(result)
                .hasSize(2);


        assertThat(
                result.get(0).getNewStatus()
        )
                .isEqualTo(
                        JobApplication.JobStatus.OFFER
                );


        assertThat(
                result.get(1).getNewStatus()
        )
                .isEqualTo(
                        JobApplication.JobStatus.INTERVIEW
                );


        assertThat(
                result.get(0).getChangedAt()
        )
                .isAfter(
                        result.get(1).getChangedAt()
                );
    }
}