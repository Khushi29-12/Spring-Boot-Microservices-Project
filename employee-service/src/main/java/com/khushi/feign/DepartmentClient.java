package com.khushi.feign;

import com.khushi.dto.DepartmentResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "department-service")
public interface DepartmentClient {

    @GetMapping("/api/departments/{id}")
    DepartmentResponseDTO getDepartment(@PathVariable("id") Long id);
}
