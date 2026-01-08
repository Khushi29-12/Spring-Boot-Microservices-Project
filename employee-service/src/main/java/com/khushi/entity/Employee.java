package com.khushi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.time.LocalDate;

    @Entity
    @Table(name = "employees")
    @Getter
    @Setter
    public class Employee {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long empId;
        @Column(nullable = false)
        private String firstName;
        @Column(nullable = false)
        private String lastName;
        @Column(nullable = false,unique = true)
        private String email;
        private String phone;

        //Foreign key reference (no JPA relation in microservices)
        @Column(nullable = true)
        private Long departmentId;

        private String role;
        private Double salary;

        private LocalDate hireDate = LocalDate.now();



    }
