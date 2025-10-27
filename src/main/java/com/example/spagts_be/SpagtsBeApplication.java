package com.example.spagts_be;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.example.spagts_be")
public class SpagtsBeApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpagtsBeApplication.class, args);
    }

}
