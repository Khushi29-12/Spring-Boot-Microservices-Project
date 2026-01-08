package com.khushi.feign;

import com.khushi.dto.DepartmentResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class DepartmentFallback implements DepartmentClient {

    @Override
    public DepartmentResponseDTO getDepartment(Long id) {
        DepartmentResponseDTO dto = new DepartmentResponseDTO();
        dto.setDeptId(id);
        dto.setDeptName("N/A");
        dto.setDeptCode("N/A");
        return dto;
    }
}