package com.jinay.springboot.leaning.mycoolapp.repository;

import com.jinay.springboot.leaning.mycoolapp.rest.job.JobApplication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository
        extends JpaRepository<JobApplication, Long> {


    @Override
    @EntityGraph(attributePaths = "company")
    Page<JobApplication> findAll(
            Pageable pageable
    );


    @EntityGraph(attributePaths = "company")
    Page<JobApplication> findByStatus(
            JobApplication.JobStatus status,
            Pageable pageable
    );
}