package com.jinay.springboot.leaning.mycoolapp.repository;

import com.jinay.springboot.leaning.mycoolapp.rest.company.Company;
import com.jinay.springboot.leaning.mycoolapp.rest.job.JobApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class JobRepositoryTest {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private CompanyRepository companyRepository;


    @Test
    void shouldFindJobsByStatus() {

        // ARRANGE

        Company google =
                companyRepository.save(
                        new Company("Google")
                );


        Company amazon =
                companyRepository.save(
                        new Company("Amazon")
                );


        JobApplication googleApplied =
                new JobApplication(
                        google,
                        "Software Engineer",
                        JobApplication.JobStatus.APPLIED
                );


        JobApplication googleInterview =
                new JobApplication(
                        google,
                        "Backend Engineer",
                        JobApplication.JobStatus.INTERVIEW
                );


        JobApplication amazonApplied =
                new JobApplication(
                        amazon,
                        "Java Developer",
                        JobApplication.JobStatus.APPLIED
                );


        jobRepository.save(googleApplied);

        jobRepository.save(googleInterview);

        jobRepository.save(amazonApplied);


        Pageable pageable =
                PageRequest.of(
                        0,
                        10
                );


        // ACT

        Page<JobApplication> result =
                jobRepository.findByStatus(
                        JobApplication.JobStatus.APPLIED,
                        pageable
                );


        // ASSERT

        assertThat(
                result.getContent()
        )
                .hasSize(2);


        assertThat(
                result.getContent()
        )
                .extracting(
                        JobApplication::getPosition
                )
                .containsExactlyInAnyOrder(
                        "Software Engineer",
                        "Java Developer"
                );


        assertThat(
                result.getContent()
        )
                .extracting(
                        JobApplication::getStatus
                )
                .containsOnly(
                        JobApplication.JobStatus.APPLIED
                );
    }


    @Test
    void shouldReturnEmptyPageWhenStatusDoesNotExist() {

        Company google =
                companyRepository.save(
                        new Company("Google")
                );


        JobApplication job =
                new JobApplication(
                        google,
                        "Software Engineer",
                        JobApplication.JobStatus.APPLIED
                );


        jobRepository.save(job);


        Pageable pageable =
                PageRequest.of(
                        0,
                        10
                );


        Page<JobApplication> result =
                jobRepository.findByStatus(
                        JobApplication.JobStatus.OFFER,
                        pageable
                );


        assertThat(
                result.getContent()
        )
                .isEmpty();


        assertThat(
                result.getTotalElements()
        )
                .isZero();
    }
}