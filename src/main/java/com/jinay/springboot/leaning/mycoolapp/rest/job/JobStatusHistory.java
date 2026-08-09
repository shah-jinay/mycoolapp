package com.jinay.springboot.leaning.mycoolapp.rest.job;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.time.Instant;

@Entity
public class JobStatusHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "job_id",
            nullable = false
    )
    private JobApplication job;


    @Enumerated(EnumType.STRING)
    private JobApplication.JobStatus oldStatus;


    @Enumerated(EnumType.STRING)
    private JobApplication.JobStatus newStatus;


    private Instant changedAt;


    public JobStatusHistory() {
    }


    public JobStatusHistory(
            JobApplication job,
            JobApplication.JobStatus oldStatus,
            JobApplication.JobStatus newStatus,
            Instant changedAt
    ) {
        this.job = job;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
        this.changedAt = changedAt;
    }


    public Long getId() {
        return id;
    }


    public JobApplication getJob() {
        return job;
    }


    public JobApplication.JobStatus getOldStatus() {
        return oldStatus;
    }


    public JobApplication.JobStatus getNewStatus() {
        return newStatus;
    }


    public Instant getChangedAt() {
        return changedAt;
    }
}