package com.jinay.springboot.leaning.mycoolapp;

import com.jinay.springboot.leaning.mycoolapp.repository.CompanyRepository;
import com.jinay.springboot.leaning.mycoolapp.repository.JobRepository;
import com.jinay.springboot.leaning.mycoolapp.repository.JobStatusHistoryRepository;
import com.jinay.springboot.leaning.mycoolapp.rest.company.Company;
import com.jinay.springboot.leaning.mycoolapp.rest.job.JobApplication;
import com.jinay.springboot.leaning.mycoolapp.rest.job.JobStatusHistory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class JobApplicationIntegrationTest {


    @Autowired
    private MockMvc mockMvc;


    @Autowired
    private CompanyRepository companyRepository;


    @Autowired
    private JobRepository jobRepository;


    @Autowired
    private JobStatusHistoryRepository
            jobStatusHistoryRepository;


    @BeforeEach
    void cleanDatabase() {

        jobStatusHistoryRepository.deleteAll();

        jobRepository.deleteAll();

        companyRepository.deleteAll();
    }


    @Test
    void shouldCreateAndReadJobThroughFullApplication()
            throws Exception {

        Company google =
                companyRepository.save(
                        new Company("Google")
                );


        String requestBody =
                """
                {
                  "companyId": %d,
                  "position": "Software Engineer",
                  "status": "APPLIED"
                }
                """.formatted(
                        google.getId()
                );


        mockMvc.perform(
                        post("/jobs")

                                .contentType(
                                        MediaType.APPLICATION_JSON
                                )

                                .content(
                                        requestBody
                                )
                )

                .andExpect(
                        status().isCreated()
                )

                .andExpect(
                        jsonPath("$.companyId")
                                .value(
                                        google.getId()
                                )
                )

                .andExpect(
                        jsonPath("$.companyName")
                                .value("Google")
                )

                .andExpect(
                        jsonPath("$.position")
                                .value(
                                        "Software Engineer"
                                )
                )

                .andExpect(
                        jsonPath("$.status")
                                .value("APPLIED")
                );


        List<JobApplication> savedJobs =
                jobRepository.findAll();


        assertThat(savedJobs)
                .hasSize(1);


        JobApplication savedJob =
                savedJobs.get(0);


        assertThat(
                savedJob.getPosition()
        )
                .isEqualTo(
                        "Software Engineer"
                );


        assertThat(
                savedJob.getStatus()
        )
                .isEqualTo(
                        JobApplication.JobStatus.APPLIED
                );


        mockMvc.perform(
                        get(
                                "/jobs/{id}",
                                savedJob.getId()
                        )
                )

                .andExpect(
                        status().isOk()
                )

                .andExpect(
                        jsonPath("$.id")
                                .value(
                                        savedJob.getId()
                                )
                )

                .andExpect(
                        jsonPath("$.companyName")
                                .value("Google")
                )

                .andExpect(
                        jsonPath("$.position")
                                .value(
                                        "Software Engineer"
                                )
                )

                .andExpect(
                        jsonPath("$.status")
                                .value("APPLIED")
                );
    }


    @Test
    void shouldUpdateStatusAndCreateHistory()
            throws Exception {

        Company google =
                companyRepository.save(
                        new Company("Google")
                );


        JobApplication job =
                jobRepository.save(
                        new JobApplication(
                                google,
                                "Software Engineer",
                                JobApplication.JobStatus.APPLIED
                        )
                );


        mockMvc.perform(
                        patch(
                                "/jobs/{id}/status",
                                job.getId()
                        )

                                .contentType(
                                        MediaType.APPLICATION_JSON
                                )

                                .content(
                                        """
                                        {
                                          "status": "INTERVIEW"
                                        }
                                        """
                                )
                )

                .andExpect(
                        status().isOk()
                )

                .andExpect(
                        jsonPath("$.status")
                                .value(
                                        "INTERVIEW"
                                )
                );


        JobApplication updatedJob =
                jobRepository
                        .findById(
                                job.getId()
                        )
                        .orElseThrow();


        assertThat(
                updatedJob.getStatus()
        )
                .isEqualTo(
                        JobApplication.JobStatus.INTERVIEW
                );


        List<JobStatusHistory> history =
                jobStatusHistoryRepository
                        .findByJob_IdOrderByChangedAtDesc(
                                job.getId()
                        );


        assertThat(history)
                .hasSize(1);


        JobStatusHistory change =
                history.get(0);


        assertThat(
                change.getOldStatus()
        )
                .isEqualTo(
                        JobApplication.JobStatus.APPLIED
                );


        assertThat(
                change.getNewStatus()
        )
                .isEqualTo(
                        JobApplication.JobStatus.INTERVIEW
                );
    }
}