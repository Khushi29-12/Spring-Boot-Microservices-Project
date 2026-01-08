package com.khushi.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;


    @Getter
    @Setter
    public class EmployeeRequestDTO {

        @NotBlank(message = "First name is mandatory")
        private String firstName;

        @NotBlank(message = "Last name is mandatory")
        private String lastName;

        @Email(message = "Invalid email")
        private String email;

        @Pattern(regexp = "\\d{10}", message = "Phone must be 10 digits")
        private String phone;

        @NotNull(message = "Department required")
        private Long departmentId;


        @NotBlank(message = "Role required")
        private String role;

        @NotNull(message = "Salary required")
        @Positive(message = "Salary must be positive")
        private Double salary;

}
