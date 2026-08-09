package com.jinay.springboot.leaning.mycoolapp.rest.company;

import com.jinay.springboot.leaning.mycoolapp.application.CompanyService;
import com.jinay.springboot.leaning.mycoolapp.rest.company.dto.CompanyResponse;
import com.jinay.springboot.leaning.mycoolapp.rest.company.dto.CreateCompanyRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;


@RestController
@RequestMapping("/companies")
public class CompanyController {

    private final CompanyService companyService;


    public CompanyController(
            CompanyService companyService
    ) {
        this.companyService = companyService;
    }


    @GetMapping
    public List<CompanyResponse> getCompanies() {

        return companyService.getCompanies();
    }


    @GetMapping("/{id}")
    public CompanyResponse getCompany(
            @PathVariable Long id
    ) {

        return companyService.getCompany(id);
    }


    @PostMapping
    public ResponseEntity<CompanyResponse>
    createCompany(

            @Valid
            @RequestBody
            CreateCompanyRequest request

    ) {

        CompanyResponse createdCompany =
                companyService
                        .createCompany(request);


        URI location =
                ServletUriComponentsBuilder
                        .fromCurrentRequest()
                        .path("/{id}")
                        .buildAndExpand(
                                createdCompany.id()
                        )
                        .toUri();


        return ResponseEntity
                .created(location)
                .body(createdCompany);
    }
}