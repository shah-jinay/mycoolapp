package com.jinay.springboot.leaning.mycoolapp.rest.job;

import com.jinay.springboot.leaning.mycoolapp.application.JobService;
import com.jinay.springboot.leaning.mycoolapp.rest.job.dto.CreateJobRequest;
import com.jinay.springboot.leaning.mycoolapp.rest.job.dto.JobResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(JobController.class)
class JobControllerTest {

    @Autowired
    private MockMvc mockMvc;


    @MockitoBean
    private JobService jobService;


    @Test
    void shouldReturnJobWhenJobExists()
            throws Exception {

        JobResponse response =
                new JobResponse(
                        1L,
                        10L,
                        "Google",
                        "Software Engineer",
                        JobApplication.JobStatus.APPLIED
                );


        when(
                jobService.getJob(1L)
        ).thenReturn(response);


        mockMvc.perform(
                        get("/jobs/1")
                )
                .andExpect(
                        status().isOk()
                )
                .andExpect(
                        jsonPath("$.id")
                                .value(1)
                )
                .andExpect(
                        jsonPath("$.companyId")
                                .value(10)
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


        verify(jobService)
                .getJob(1L);
    }


    @Test
    void shouldReturn404WhenJobDoesNotExist()
            throws Exception {

        when(
                jobService.getJob(999L)
        ).thenThrow(
                new JobNotFoundException(999L)
        );


        mockMvc.perform(
                        get("/jobs/999")
                )
                .andExpect(
                        status().isNotFound()
                )
                .andExpect(
                        jsonPath("$.title")
                                .value(
                                        "Job Not Found"
                                )
                )
                .andExpect(
                        jsonPath("$.status")
                                .value(404)
                )
                .andExpect(
                        jsonPath("$.detail")
                                .value(
                                        "Job with id 999 was not found"
                                )
                );
    }


    @Test
    void shouldCreateJobWhenRequestIsValid()
            throws Exception {

        CreateJobRequest request =
                new CreateJobRequest(
                        10L,
                        "Software Engineer",
                        JobApplication.JobStatus.APPLIED
                );


        JobResponse response =
                new JobResponse(
                        1L,
                        10L,
                        "Google",
                        "Software Engineer",
                        JobApplication.JobStatus.APPLIED
                );


        when(
                jobService.createJob(request)
        ).thenReturn(response);


        mockMvc.perform(
                        post("/jobs")

                                .contentType(
                                        MediaType.APPLICATION_JSON
                                )

                                .content("""
                                        {
                                          "companyId": 10,
                                          "position": "Software Engineer",
                                          "status": "APPLIED"
                                        }
                                        """)
                )

                .andExpect(
                        status().isCreated()
                )

                .andExpect(
                        header().string(
                                "Location",
                                "http://localhost/jobs/1"
                        )
                )

                .andExpect(
                        jsonPath("$.id")
                                .value(1)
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


        verify(jobService)
                .createJob(request);
    }


    @Test
    void shouldReturn400WhenCreateRequestIsInvalid()
            throws Exception {

        mockMvc.perform(
                        post("/jobs")

                                .contentType(
                                        MediaType.APPLICATION_JSON
                                )

                                .content("""
                                        {
                                          "companyId": null,
                                          "position": "",
                                          "status": null
                                        }
                                        """)
                )

                .andExpect(
                        status().isBadRequest()
                )

                .andExpect(
                        jsonPath("$.title")
                                .value(
                                        "Validation Failed"
                                )
                )

                .andExpect(
                        jsonPath("$.status")
                                .value(400)
                );


        verifyNoInteractions(
                jobService
        );
    }


    @Test
    void shouldReturn204WhenJobIsDeleted()
            throws Exception {

        mockMvc.perform(
                        delete("/jobs/1")
                )
                .andExpect(
                        status().isNoContent()
                );


        verify(jobService)
                .deleteJob(1L);
    }
}