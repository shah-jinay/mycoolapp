package com.jinay.springboot.leaning.mycoolapp.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;


@Component
@ConfigurationProperties(prefix = "app")
public class JobTrackerProperties {

    private String frontendUrl;

    private Jobs jobs = new Jobs();


    public String getFrontendUrl() {
        return frontendUrl;
    }


    public void setFrontendUrl(
            String frontendUrl
    ) {
        this.frontendUrl = frontendUrl;
    }


    public Jobs getJobs() {
        return jobs;
    }


    public void setJobs(
            Jobs jobs
    ) {
        this.jobs = jobs;
    }


    public static class Jobs {

        private int defaultPageSize;

        private int maxPageSize;


        public int getDefaultPageSize() {
            return defaultPageSize;
        }


        public void setDefaultPageSize(
                int defaultPageSize
        ) {
            this.defaultPageSize =
                    defaultPageSize;
        }


        public int getMaxPageSize() {
            return maxPageSize;
        }


        public void setMaxPageSize(
                int maxPageSize
        ) {
            this.maxPageSize =
                    maxPageSize;
        }
    }
}