package com.application;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmployeeManagementApplication {
    private static final Logger log = LoggerFactory.getLogger(EmployeeManagementApplication.class);

    public static void main(String[] args) {
        log.info("Employee Management Application Starting");

        SpringApplication.run(EmployeeManagementApplication.class, args);

        log.info("Employee Management Application Started successfully");

    }
}
