package com.khushi.repository;

import com.khushi.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository
            extends JpaRepository<Department, Long> {
    }

