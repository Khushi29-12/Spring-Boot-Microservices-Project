package com.khushi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
    @Table(name = "department")
    @Data
    public class Department {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long deptId;

        @NotBlank
        private String deptName;

        @NotBlank
        private String deptCode;
    }


