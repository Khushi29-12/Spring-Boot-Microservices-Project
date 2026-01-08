package com.khushi.dto;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter

  public class EmployeeResponseDTO {
        private Long empId;
        private String fullName;
        private String email;
        private String phone;
        private Long departmentId;
        private String role;
        private Double salary;
        private LocalDate hireDate;

        // getters and setters
    }
