package com.isaactreinos.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableScheduling
@EnableJpaRepositories(basePackages = "com.isaactreinos.api.repository")
@EntityScan(basePackages = "com.isaactreinos.api.model")
@EnableTransactionManagement
public class AcademiaApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(AcademiaApiApplication.class, args);
    }

}
