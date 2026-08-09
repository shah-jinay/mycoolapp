package com.jinay.springboot.leaning.mycoolapp.rest.company;

public class CompanyNotFoundException
        extends RuntimeException {

    public CompanyNotFoundException(Long id) {
        super(
                "Company with id "
                        + id
                        + " was not found"
        );
    }
}