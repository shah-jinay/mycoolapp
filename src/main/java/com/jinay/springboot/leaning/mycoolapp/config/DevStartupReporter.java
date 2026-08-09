package com.jinay.springboot.leaning.mycoolapp.config;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;


@Component
@Profile("dev")
public class DevStartupReporter {

    private final JobTrackerProperties properties;


    public DevStartupReporter(
            JobTrackerProperties properties
    ) {
        this.properties = properties;
    }


    @PostConstruct
    public void printDevelopmentConfiguration() {

        System.out.println(
                "Frontend URL: "
                        + properties.getFrontendUrl()
        );


        System.out.println(
                "Default job page size: "
                        + properties
                        .getJobs()
                        .getDefaultPageSize()
        );


        System.out.println(
                "Maximum job page size: "
                        + properties
                        .getJobs()
                        .getMaxPageSize()
        );
    }
}