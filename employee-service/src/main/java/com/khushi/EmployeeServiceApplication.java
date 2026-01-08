package com.khushi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication
@EnableFeignClients        // Enable Feign clients
@EnableDiscoveryClient     // Enable Eureka discovery
public class EmployeeServiceApplication {


        public static void main(String[] args) {
            SpringApplication.run(EmployeeServiceApplication.class, args);
        }
    }

