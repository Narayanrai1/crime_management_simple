package com.crimerecord.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * Spring Boot Web Application for Crime Record Management System
 * Accessible at: http://localhost:8080/
 */
@SpringBootApplication
@ComponentScan(basePackages = {"com.crimerecord.web", "com.crimerecord.service"})
public class WebApplication {

    public static void main(String[] args) {
        SpringApplication.run(WebApplication.class, args);
        System.out.println("\n=====================================");
        System.out.println("Crime Record Management System - Web");
        System.out.println("=====================================");
        System.out.println("Access at: http://localhost:8080/");
        System.out.println("=====================================\n");
    }
}
