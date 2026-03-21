package com.abernathyclinic.medilabo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("com.abernathyclinic.medilabo") // 👈 THIS FIXES YOUR 404
public class MedilaboApplication {

    public static void main(String[] args) {
        SpringApplication.run(MedilaboApplication.class, args);
    }
}
