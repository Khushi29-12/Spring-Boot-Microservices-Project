package com.khushi.repository;

import com.khushi.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;


    public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    }


