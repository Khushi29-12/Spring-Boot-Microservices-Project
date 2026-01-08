package com.khushi.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class EmployeeWithDepartmentResponse {

    private Long empId;
    private String fullName;
    private String email;
    private String phone;

    // Department details
    private Long departmentId;
    private String departmentName;
    private String departmentCode;

    private String role;
    private Double salary;
    private LocalDate hireDate;
}
