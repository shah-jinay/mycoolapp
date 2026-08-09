package com.jinay.springboot.leaning.mycoolapp.rest.job;

import com.jinay.springboot.leaning.mycoolapp.rest.company.Company;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class JobApplication {

    public enum JobStatus {
        APPLIED,
        INTERVIEW,
        OFFER,
        REJECTED,
        WITHDRAWN
    }


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "company_id",
            nullable = false
    )
    private Company company;


    private String position;


    @Enumerated(EnumType.STRING)
    private JobStatus status;


    public JobApplication() {
    }


    public JobApplication(
            Company company,
            String position,
            JobStatus status
    ) {
        this.company = company;
        this.position = position;
        this.status = status;
    }


    public Long getId() {
        return id;
    }


    public Company getCompany() {
        return company;
    }


    public void setCompany(Company company) {
        this.company = company;
    }


    public String getPosition() {
        return position;
    }


    public void setPosition(String position) {
        this.position = position;
    }


    public JobStatus getStatus() {
        return status;
    }


    public void setStatus(JobStatus status) {
        this.status = status;
    }
}