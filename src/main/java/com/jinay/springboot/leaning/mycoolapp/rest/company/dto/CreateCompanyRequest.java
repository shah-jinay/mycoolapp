package com.jinay.springboot.leaning.mycoolapp.rest.company.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateCompanyRequest(

        @NotBlank(message = "Company name is required")
        String name

) {
}