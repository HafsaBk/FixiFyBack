package com.produitsservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.cloud.openfeign.EnableFeignClients;
@SpringBootApplication
@EnableFeignClients
public class ProduitsServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProduitsServiceApplication.class, args);
    }

}
