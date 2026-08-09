package com.jinay.springboot.leaning.mycoolapp.rest.company;

import com.jinay.springboot.leaning.mycoolapp.rest.job.JobApplication;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "company")
    private List<JobApplication> jobs = new ArrayList<>();


    public Company() {
    }


    public Company(String name) {
        this.name = name;
    }


    public Long getId() {
        return id;
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public List<JobApplication> getJobs() {
        return jobs;
    }
}