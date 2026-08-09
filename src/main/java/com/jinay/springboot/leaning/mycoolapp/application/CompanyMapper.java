package com.jinay.springboot.leaning.mycoolapp.application;

import com.jinay.springboot.leaning.mycoolapp.rest.company.Company;
import com.jinay.springboot.leaning.mycoolapp.rest.company.dto.CompanyResponse;
import com.jinay.springboot.leaning.mycoolapp.rest.company.dto.CreateCompanyRequest;
import org.springframework.stereotype.Component;

@Component
public class CompanyMapper {

    public Company toEntity(
            CreateCompanyRequest request
    ) {

        return new Company(
                request.name()
        );
    }


    public CompanyResponse toResponse(
            Company company
    ) {

        return new CompanyResponse(
                company.getId(),
                company.getName()
        );
    }
}