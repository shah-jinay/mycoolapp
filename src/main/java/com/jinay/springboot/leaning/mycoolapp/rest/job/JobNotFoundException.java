package com.jinay.springboot.leaning.mycoolapp.rest.job;

public class JobNotFoundException
        extends RuntimeException {

    public JobNotFoundException(Long id) {
        super("Job with id " + id + " was not found");
    }
}