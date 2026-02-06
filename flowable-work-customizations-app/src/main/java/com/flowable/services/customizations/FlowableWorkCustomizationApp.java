package com.flowable.services.customizations;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.freemarker.FreeMarkerAutoConfiguration;

@SpringBootApplication(exclude = FreeMarkerAutoConfiguration.class)
public class FlowableWorkCustomizationApp {

    public static void main(String[] args) {
        SpringApplication.run(FlowableWorkCustomizationApp.class, args);
    }

}
