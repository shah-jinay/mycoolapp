package com.jinay.springboot.leaning.mycoolapp.rest.exception;

import com.jinay.springboot.leaning.mycoolapp.rest.company.CompanyNotFoundException;
import com.jinay.springboot.leaning.mycoolapp.rest.job.JobNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(JobNotFoundException.class)
    public ProblemDetail handleJobNotFound(
            JobNotFoundException exception
    ) {

        ProblemDetail problem =
                ProblemDetail.forStatus(
                        HttpStatus.NOT_FOUND
                );

        problem.setTitle(
                "Job Not Found"
        );

        problem.setDetail(
                exception.getMessage()
        );

        return problem;
    }


    @ExceptionHandler(CompanyNotFoundException.class)
    public ProblemDetail handleCompanyNotFound(
            CompanyNotFoundException exception
    ) {

        ProblemDetail problem =
                ProblemDetail.forStatus(
                        HttpStatus.NOT_FOUND
                );

        problem.setTitle(
                "Company Not Found"
        );

        problem.setDetail(
                exception.getMessage()
        );

        return problem;
    }


    @ExceptionHandler(
            MethodArgumentNotValidException.class
    )
    public ProblemDetail handleValidation(
            MethodArgumentNotValidException exception
    ) {

        ProblemDetail problem =
                ProblemDetail.forStatus(
                        HttpStatus.BAD_REQUEST
                );

        problem.setTitle(
                "Validation Failed"
        );

        problem.setDetail(
                "One or more fields are invalid"
        );

        return problem;
    }
}