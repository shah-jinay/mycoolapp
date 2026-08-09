package com.jinay.springboot.leaning.mycoolapp.repository;

import com.jinay.springboot.leaning.mycoolapp.rest.job.JobStatusHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobStatusHistoryRepository
        extends JpaRepository<JobStatusHistory, Long> {


    List<JobStatusHistory>
    findByJob_IdOrderByChangedAtDesc(
            Long jobId
    );
}