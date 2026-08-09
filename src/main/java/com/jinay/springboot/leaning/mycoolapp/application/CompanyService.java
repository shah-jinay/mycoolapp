package com.jinay.springboot.leaning.mycoolapp.application;

import com.jinay.springboot.leaning.mycoolapp.repository.CompanyRepository;
import com.jinay.springboot.leaning.mycoolapp.rest.company.Company;
import com.jinay.springboot.leaning.mycoolapp.rest.company.CompanyNotFoundException;
import com.jinay.springboot.leaning.mycoolapp.rest.company.dto.CompanyResponse;
import com.jinay.springboot.leaning.mycoolapp.rest.company.dto.CreateCompanyRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyService {

    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;


    public CompanyService(
            CompanyRepository companyRepository,
            CompanyMapper companyMapper
    ) {
        this.companyRepository = companyRepository;
        this.companyMapper = companyMapper;
    }


    public List<CompanyResponse> getCompanies() {

        return companyRepository
                .findAll()
                .stream()
                .map(companyMapper::toResponse)
                .toList();
    }


    public CompanyResponse getCompany(Long id) {

        Company company =
                findCompany(id);

        return companyMapper.toResponse(company);
    }


    public CompanyResponse createCompany(
            CreateCompanyRequest request
    ) {

        Company company =
                companyMapper.toEntity(request);

        Company saved =
                companyRepository.save(company);

        return companyMapper.toResponse(saved);
    }


    private Company findCompany(Long id) {

        return companyRepository
                .findById(id)
                .orElseThrow(() ->
                        new CompanyNotFoundException(id)
                );
    }
}